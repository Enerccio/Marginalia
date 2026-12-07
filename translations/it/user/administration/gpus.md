---
label: GPU
order: 84
---

# GPU

Spesso una scheda grafica può ospitare un solo modello alla volta: il modello linguistico, oppure il modello per le immagini, oppure il modello vocale. La scheda **GPUs** della
pagina Admin permette ai modelli e ai server che stanno sulla stessa scheda grafica di usarla a turno, così che un'immagine o un audiolibro non partano mentre il modello
linguistico la occupa tutta, e il modello linguistico torni quando serve.

La configuri una volta sola, come amministratore; poi ogni utente sceglie un lock per la propria AI o per i propri backend.

<a id="what-it-is-made-of"></a>

## Di che cosa è fatto

| | |
|---|---|
| **GPU** | Una scheda grafica (o una qualsiasi macchina che ospita un modello alla volta): il suo nome, **Also used outside Marginalia** (vedi [più sotto](#a-gpu-that-others-use-too)) e il **card arbiter** con il suo token, quando altri programmi condividono la scheda tramite gpu-control (vedi [Condividere la scheda con altri programmi](#sharing-the-card-with-other-programs)). |
| **GPU lock** | Un modo di usare una GPU: che cosa vi è caricato. Per esempio *Modello linguistico*, *ComfyUI* e *Voce* sulla stessa GPU. Un lock ha due elenchi ordinati di passi: gli **acquire steps** lo caricano (avviano un container, caricano un modello, scaricano ciò che deve prima andarsene), i **release steps** liberano la scheda (fermano il container, scaricano il modello). Un terzo elenco, gli **steps before every job**, viene eseguito prima di ogni lavoro del lock, che la GPU lo abbia caricato o no (prima degli acquire steps quando non lo ha): serve per ciò di cui bisogna accertarsi ogni volta, perché qualcos'altro potrebbe aver usato la scheda. **Jobs at once** limita quanti lavori del lock vengono eseguiti insieme (un server di immagini che ne crea una alla volta: 1; 0 per nessun limite). Su una GPU con un card arbiter, **Models on the card** e **Containers on the card** indicano che cosa deve esserci sulla scheda per quel lock. |
| **GPU step** | Una richiesta HTTP: un indirizzo, un metodo, delle intestazioni (`Name: value`, una per riga, salvate cifrate, quindi vi si può scrivere una chiave bearer), un corpo, un tempo massimo (vuoto: 60 secondi) e un'attesa dopo la risposta. Un passo può essere usato da più lock, per esempio un unico passo *scarica il modello linguistico* che sia il lock delle immagini sia quello della voce eseguono per primo. **Test** esegue subito la richiesta. |

![La finestra di un lock](../../images/gpu-lock-dialog.png)

Scegli il lock in:

- le [impostazioni di una AI](../inference-providers.md) (**GPU lock** nelle impostazioni generali), per il modello linguistico;
- un backend dell'[Image Generator](../extensions/image-generator.md#one-gpu-for-the-model-and-the-images);
- un backend dell'[Audiobook](../extensions/audiobook-server.md#one-gpu-for-the-model-and-the-speech).

La casella **GPU lock** viene mostrata solo quando esiste almeno un lock.

<a id="variables-in-the-steps"></a>

## Variabili nei passi

Un passo può indicare a che cosa serve il lavoro, così un solo passo va bene per più modelli e non occorre modificare i lock quando ne provi un altro. Nell'indirizzo,
nelle intestazioni e nel corpo:

| Variabile | È |
|---|---|
| `{{model}}` | il modello usato dal lavoro: l'id del modello della AI (come compare nelle impostazioni della AI, per esempio `openai/big-32b` tramite LiteLLM), il modello di un backend per audiolibri (`higgs-audio-v3`, `chatterbox-turbo`), del riconoscimento vocale o del backend per le immagini; vuoto per un lavoro che non ne ha uno (la pulizia delle clip) |
| `{{lock}}` | il nome del lock |
| `{{text_model}}` | solo per un lavoro di generazione di testo: l'id del modello della sua AI (lo stesso di `{{model}}`); vuoto per i lavori di voce e immagini |
| `{{last_text_model}}` | per ogni lavoro: il modello dell'ultima generazione di testo su questo lock, ricordato dal momento in cui quel lavoro inizia (quindi un lavoro di testo vede il proprio); vuoto prima della prima generazione di testo e dopo un riavvio di Marginalia |

I filtri modificano il valore: `{{model | strip:openai/}}` toglie il prefisso quando il valore inizia con esso (il nome della route di LiteLLM, che il
server che sta dietro non conosce), `{{model | last}}` tiene ciò che segue l'ultimo `/`, `{{model | json}}` applica l'escape per una stringa JSON e
`{{model | url}}` lo codifica per un indirizzo; si possono concatenare (`{{model | last | json}}`). Gli acquire steps e gli steps before every job
ricevono i valori del lavoro; i release steps ricevono quelli dell'ultimo lavoro del lock caricato (il modello da scaricare). **Test**
esegue un passo con le variabili vuote.

<a id="how-the-turns-work"></a>

## Come funzionano i turni

- Ogni richiesta a un modello, ogni immagine e ogni blocco o campione di un audiolibro prende il lock della propria AI o del proprio backend **per la sola durata del lavoro**.
- Quando la GPU è già caricata con quel lock, il lavoro parte subito e non viene eseguito alcun passo, tranne gli **steps before every job** del lock.
- Quando è caricata con un altro lock, il lavoro aspetta che i lavori di quel lock siano finiti. Poi vengono eseguiti i **release steps** di quel lock (tutti,
  anche se uno fallisce), quindi gli steps before every job e gli **acquire steps** del nuovo lock (in ordine; il primo errore li interrompe e il lavoro fallisce con
  il messaggio del passo).
- Quando un release step fallisce, il nuovo lock non viene caricato affatto (la scheda potrebbe essere ancora piena): il lavoro fallisce con l'errore e la GPU resta
  con il lock che aveva. Il lavoro successivo di un altro lock prova di nuovo a liberarla.
- Dopo un lavoro la GPU **resta caricata** con il suo lock. Niente viene scaricato a tempo: una finestra delle immagini lasciata aperta, ridotta o chiusa
  non tiene occupata alcuna GPU, e il modello per le immagini resta caricato finché il modello linguistico (o un altro lock) non ha bisogno della scheda.
- I lavori aspettano nell'ordine in cui sono arrivati. Quando un lavoro è in attesa di un altro lock, i nuovi lavori del lock caricato si mettono in coda dietro di lui, così un modello
  linguistico molto impegnato non può far aspettare un'immagine all'infinito.
- Una AI o un backend senza lock, o con un lock che è stato eliminato, non aspetta niente.

Che cosa contiene una GPU è noto solo mentre l'applicazione è in esecuzione: dopo un riavvio non risulta caricato nulla, e il primo lavoro esegue solo i propri
acquire steps.

<a id="a-gpu-that-others-use-too"></a>

## Una GPU usata anche da altri

I lock mettono in ordine solo i lavori di Marginalia. Ciò che Marginalia sa del contenuto della scheda deriva dai propri lavori: dopo un riavvio di Marginalia, o quando un altro
programma, uno script o una persona carica un modello sulla scheda (una richiesta al router che risveglia il modello linguistico, un workflow messo in coda dalla pagina di ComfyUI),
ciò che Marginalia crede sia caricato è sbagliato, e un lavoro potrebbe partire su una scheda piena.

- **Also used outside Marginalia** sulla GPU fa sì che Marginalia smetta di fidarsi di ciò che sa: gli **acquire steps vengono eseguiti prima di ogni lavoro**, non solo
  quando la GPU cambia lock (i release steps vengono ancora eseguiti solo al cambio). Gli acquire steps di ogni lock devono allora fare spazio da soli (scaricare gli
  altri modelli, fermare l'altro server) e poter essere ripetuti senza problemi: l'avvio di un server già in esecuzione, lo scaricamento di un modello non caricato e l'arresto
  di un container già fermo devono rispondere con un esito positivo, altrimenti ogni lavoro fallisce. Il costo è quello di queste richieste a ogni lavoro.
- Gli **steps before every job** fanno lo stesso per un singolo lock, senza toccare gli altri: solo i passi da controllare ogni volta (scaricare i modelli dell'altro
  programma, accertarsi che un server risponda) vengono eseguiti prima di ogni lavoro, il resto solo al cambio.
- Il posto sicuro per tutto questo è la macchina stessa della GPU, da cui passano tutti gli utenti: un proxy il cui *avvia ComfyUI* scarica prima il modello linguistico,
  un hook del router che ferma ComfyUI prima di caricare il modello linguistico. Così nessuno può riempire la scheda due volte, qualunque sia il programma che lo chiede.
<a id="sharing-the-card-with-other-programs"></a>

## Condividere la scheda con altri programmi

I passaggi descritti sopra fanno sì che i lavori di Marginalia si alternino, e *Also used outside Marginalia* le fa controllare la scheda prima di ogni lavoro. Questo non basta quando nello stesso momento è in esecuzione un altro programma che usa a turno la scheda (un assistente con un proprio modello e un proprio server vocale sullo stesso router `llama-server`): ogni programma controlla la scheda solo quando inizia il proprio lavoro e nulla la tiene riservata mentre il lavoro è in corso, quindi lo scaricamento fatto da un programma può buttare fuori il modello dell'altro **nel bel mezzo di una risposta**.

[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control) può fare da **arbitro della scheda**: è quello che decide chi ha la scheda. Un programma si collega a lui e detiene una **concessione** finché usa la scheda; gli altri aspettano nell'ordine in cui l'hanno chiesta. È gpu-control stesso a cambiare il contenuto della scheda: scarica i modelli e ferma i container che al prossimo detentore non servono, avvia e carica quelli che ha chiesto, e solo allora gli consegna la scheda. Dato che è l'unico a modificare la scheda, sa sempre che cosa contiene.

Per usarlo:

1. Nella GPU, imposta **Card arbiter** sull'indirizzo della concessione di gpu-control (`wss://gpu-server:8000/gpu/lease`, o semplicemente la radice di gpu-control, `http://gpu-control:8000`) e il suo **token** (`GPU_CONTROL_TOKEN`). gpu-control va raggiunto direttamente, non attraverso LiteLLM, che non inoltra la connessione.
2. In ogni blocco della GPU, scrivi che cosa deve contenere la scheda per quel blocco: **Models on the card** (gli id dei modelli del router, separati da virgole, con le variabili ammesse: `{{model | strip:openai/}}` per qualunque modello usi l'IA) e **Containers on the card** (`chatterbox`, `comfyui-amd`, i nomi che gpu-control conosce). Un blocco che esegue un modello vocale accanto al modello linguistico li elenca entrambi.
3. Rimuovi i passaggi che scaricano o fermano qualcosa (*Scarica il modello linguistico*, *Ferma ComfyUI*, `/llama/unload` con `keep`): ora lo fa gpu-control, e uno scaricamento eseguito da Marginalia per conto proprio butterebbe fuori il modello del programma che detiene la scheda. I passaggi che fanno altro (un riscaldamento, lo svuotamento di una cache) possono restare; vengono eseguiti come prima.

Come si comporta:

- Marginalia conserva la concessione **tra un lavoro e l'altro** (il modello resta caldo, come succede con un blocco caricato senza arbitro). Quando un altro programma chiede la scheda, i lavori in corso terminano, non ne partono di nuovi e Marginalia restituisce la scheda. Il suo lavoro successivo si mette in coda e riottiene la scheda quando arriva il suo turno.
- Un lavoro di un blocco che ha bisogno di modelli diversi da quelli per cui è stata concessa la scheda (un'altra IA sullo stesso blocco) chiede di nuovo la scheda.
- Quando Marginalia si ferma o perde la rete, la connessione si chiude e la scheda è subito libera; quando gpu-control si riavvia, Marginalia si ricollega con il lavoro successivo.
- Un lavoro in attesa della scheda può essere fermato come al solito. Mentre aspetta, la tab mostra chi detiene la scheda (*Waiting for the card (joi holds it)*).
- **Il costo:** quando due programmi si alternano rapidamente, ogni risposta aspetta il lavoro in corso dell'altro e il cambio (circa 20 secondi per caricare di nuovo un modello 12B). Un agente che chiama funzioni restituisce la scheda tra una chiamata e l'altra quando qualcuno sta aspettando.
- Con un arbitro della scheda, *Also used outside Marginalia* non serve: è la concessione a dire che cosa contiene la scheda.

Anche l'altro programma deve usare la concessione (Joi lo fa); uno che carica modelli per conto proprio riempie comunque la scheda sotto i piedi di chi la detiene.

<a id="the-tab"></a>

## La tab

La tab elenca le GPU con il blocco attualmente caricato su ciascuna (*Unknown* quando non è ancora stato eseguito nulla o la GPU è stata scaricata) e quanti lavori sono in esecuzione e in attesa su di essa, poi i blocchi e i passaggi, ognuno con i pulsanti per aggiungere, modificare ed eliminare. **Refresh** rilegge che cosa contengono le GPU.

![La tab GPUs con una GPU, un blocco e i passaggi](../../images/admin-gpus.png)

**Unload now** libera una GPU a mano, per esempio per usare la scheda per qualcosa al di fuori di Marginalia: aspetta i lavori in corso, esegue i passaggi di rilascio del blocco caricato e lascia la GPU in stato sconosciuto (anche quando un passaggio è fallito; il messaggio dice quale). Il lavoro successivo carica di nuovo il proprio blocco.

Eliminando una GPU si eliminano i suoi blocchi; eliminando un passaggio lo si toglie dai blocchi che lo eseguono. Le IA e i backend che indicavano un blocco eliminato funzionano senza alcun blocco.

<a id="an-example-one-card-several-models"></a>

## Un esempio: una scheda, diversi modelli

Con `llama-server` dietro LiteLLM e un proxy in stile [`tools/gpu-control`](../extensions/audiobook-server.md#what-answers-those-addresses) che avvia e ferma i container:

| Passaggio | Richiesta |
|---|---|
| Scarica il modello linguistico | `POST http://litellm:4000/v1/chat/completions` con l'intestazione `X-Llama-Unload: all` (vedi [Liberare la GPU per un altro modello](../prompt-cache.md#freeing-the-gpu-for-another-model)) |
| Avvia ComfyUI / Ferma ComfyUI | `POST http://litellm:4000/gpu/comfy/start` / `.../stop` |

Se la scheda è usata solo da Marginalia, ogni blocco la libera da ciò che ha caricato e nient'altro:

| Blocco | Passaggi di acquisizione | Passaggi di rilascio | Lavori contemporanei |
|---|---|---|---|
| Modello linguistico | (nessuno: il router lo carica con la richiesta successiva) | Scarica il modello linguistico | 1 |
| Immagini ComfyUI | Avvia ComfyUI | Ferma ComfyUI | 1 |
| Voce ComfyUI | Avvia ComfyUI | Ferma ComfyUI | 1 |
| Riconoscimento vocale ComfyUI | Avvia ComfyUI | Ferma ComfyUI | 1 |
| Pulizia delle clip | Avvia ComfyUI | Ferma ComfyUI | 1 |

Un gruppo di lavori vocali dopo una chat esegue *Scarica il modello linguistico* (il rilascio del modello linguistico) e *Avvia ComfyUI*; il messaggio di chat successivo esegue prima *Ferma ComfyUI*. I blocchi di ComfyUI sono separati di proposito: passando da uno all'altro ComfyUI viene fermato e riavviato, ed è questo che libera la memoria che un modello trattiene dopo essere stato scaricato (Higgs in fp32 trattiene circa 16 GB della memoria del server), così il modello di immagini, Higgs, il riconoscimento e i modelli di pulizia non si trovano mai insieme in memoria.

Con **Also used outside Marginalia**, invece, ogni acquisizione deve farsi spazio da sola: *Modello linguistico* acquisisce con *Ferma ComfyUI*, e ogni blocco di ComfyUI con *Scarica il modello linguistico, Avvia ComfyUI*.

Quando un altro programma usa **lo stesso router `llama-server`** con un modello proprio (per esempio un piccolo modello accanto al suo modello vocale), *Scarica il modello linguistico* butterebbe fuori anche il suo modello, e il suo scaricamento butterebbe fuori quello di Marginalia. `tools/gpu-control` ha una chiamata che scarica tutti i modelli del router **tranne** quelli indicati: un passaggio `POST http://litellm:4000/gpu/llama/unload` con il corpo `{"keep": ["{{model | strip:openai/}}"]}` (il suo README descrive il pass-through). Impostalo come **passaggio prima di ogni lavoro** di *Modello linguistico*: ogni IA su quel blocco conserva il proprio modello, qualunque tu scelga; l'altro programma fa lo stesso con il proprio modello prima di ciascuno dei suoi lavori.
Quando il modello da conservare è l'unico caricato, la chiamata non fa nulla e risponde subito, quindi nessuno dei due programmi ha bisogno di sapere dell'altro.

Quando **un solo blocco serve sia il modello linguistico sia il modello vocale** (entrambi girano fianco a fianco sulla scheda), `{{model}}` in quel passaggio corrisponde al modello vocale durante un lavoro vocale, che non coincide con nessun modello del router, e il modello linguistico verrebbe scaricato subito dopo ogni risposta. Conserva invece `{{last_text_model}}`, `{"keep": ["{{last_text_model | strip:openai/}}"]}`: ogni lavoro del blocco conserva il modello dell'ultima generazione di testo, di qualunque tipo sia il lavoro. Prima della prima generazione di testo non viene conservato nulla, ed è la prima a caricare il proprio modello.

Per ComfyUI lo stesso genere di passaggio è `POST http://litellm:4000/gpu/comfy/ensure`: non fa nulla quando ComfyUI risponde, avvia il container quando è fermo e lo riavvia quando è in esecuzione ma ComfyUI non risponde (andato in crash al suo interno, bloccato), poi aspetta che sia pronto. Come passaggio prima di ogni lavoro dei blocchi di ComfyUI, garantisce che ComfyUI sia attivo, chiunque l'abbia fermato.

L'IA del modello linguistico sceglie *Modello linguistico*, il backend delle immagini *Immagini ComfyUI*, il backend vocale *Voce ComfyUI*, mentre il [riconoscimento vocale](../extensions/audiobook.md#speech-recognition) e la [pulizia delle clip](../extensions/audiobook.md#cleanup-of-clips) dell'Audiobook scelgono i rispettivi blocchi.
