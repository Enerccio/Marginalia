---
label: Audiolibro
order: 27
---

# Audiolibro

Trasforma un libro in un audiolibro, parte per parte, con un server di sintesi vocale: una voce per il narratore e una per ogni personaggio, conservate
insieme alle parti del libro e riprodotte nel lettore. Puoi lasciarlo lavorare da solo (il modello indica chi parla e come, il server di
sintesi legge) per ottenere una bozza, oppure lavorare sulle parti una alla volta nello **Studio dell'audiolibro**, guardando esattamente che cosa viene inviato al
server di sintesi e modificandolo a mano, ed esportare il risultato come file mp3 con i segnalibri dei capitoli.

L'estensione non produce il parlato da sé: si collega a un **Chatterbox-TTS-Server** che gestisci tu (vedi
[Configurare il server di sintesi vocale](audiobook-server.md)). Il testo del libro non viene mai modificato e non viene mai inviato a nessuno se non ai server
che hai indicato; l'audio viene conservato nella tua installazione, come risorse collegate alle parti.

<a id="what-you-need"></a>

## Che cosa serve

- Un server di sintesi vocale e, se condivide la scheda grafica con il tuo modello linguistico, le richieste che gli fanno spazio e lo fermano di nuovo
  ([Configurare il server di sintesi vocale](audiobook-server.md)).
- Le voci: una breve **clip di riferimento** (da 12 a 30 secondi di una sola persona, senza musica) per ogni voce che vuoi clonare, oppure uno dei file
  di voce che il server mette a disposizione. Per il narratore serve una voce di lettura calma e costante.
- Per un libro con più voci, un modello linguistico in grado di etichettare il testo. Per impostazione predefinita è il modello del libro.
- **ffmpeg** è facoltativo. Senza di esso tutto funziona con mp3. Con ffmpeg sul server (è nell'immagine Docker, e su un computer desktop viene trovato nel `PATH` o nelle cartelle
  consuete come `/opt/homebrew/bin`; la variabile `MARGINALIA_FFMPEG` lo indica quando si trova altrove) l'esportazione dispone del formato **m4b**, e un amministratore può conservare l'audio in formato wav.

<a id="the-settings"></a>

## Le impostazioni

*Impostazioni → Extension Settings → Audiobook Settings* è il pannello del tuo account; salva la pagina *Impostazioni* dopo averlo modificato.

![Il pannello con un backend e gli attori](../../images/plugin-audiobook-settings.png)

<a id="backends"></a>

### Backend

Un backend è un server di sintesi vocale insieme al modello con cui parla. Aggiungine uno con **+**. **Duplicate** copia quello selezionato (indirizzo, chiavi, GPU lock,
voce, valori predefiniti e richieste prima e dopo un batch) con un nuovo nome: è la via più rapida per ottenere un backend con un altro modello sulla stessa macchina,
per esempio Higgs accanto a Chatterbox, dove poi cambi il modello, l'indirizzo e le richieste di avvio e di arresto.

| Impostazione | Che cosa fa |
|---|---|
| Name | Il nome mostrato nella finestra Convert. |
| Address | L'indirizzo di base del server di sintesi, o di ciò che lo inoltra, per esempio `http://localhost:8004`. |
| Chiave API | Inviata come bearer token se il server (o il tuo proxy) la richiede. Viene conservata cifrata e non viene più mostrata; digitane una nuova per sostituirla, oppure **Rimuovi la chiave**. |
| Speech model | **Chatterbox Turbo** (inglese, con tag sonori come `[sigh]`, il più veloce e quello predefinito), **Chatterbox** (inglese, con una *exaggeration* della recitazione), **Chatterbox Multilingual** (23 lingue), **DramaBox in ComfyUI** (inglese, emozioni intense; vedi [sotto](#dramabox-acted-emotions)) oppure **Higgs Audio v3 in ComfyUI** (molte lingue, rende l'umore di una battuta e suoni come pianto, affanno o gemiti; vedi [sotto](#higgs-audio-v3-emotions-and-sounds)). Il [GPU lock](../administration/gpus.md) del backend (o le richieste prima di un batch) deve lasciare caricato questo modello. Un libro che richiede un altro modello usa un altro backend. |
| GPU lock | Il [GPU lock](../administration/gpus.md) della GPU su cui gira il server, quando la condivide con il modello linguistico o con altri server (anche quello dell'[Image Generator](image-generator.md)): ogni batch e ogni campione aspetta il proprio turno sulla GPU e il lock carica per prima cosa il server di sintesi. Viene mostrato solo se l'amministratore ha configurato dei GPU lock. |
| The server is on this machine or on my network | Consente gli indirizzi della rete locale. Lascialo disattivato per un server nel cloud: in questo modo non può essere indotto a chiamare la tua macchina. |
| Timeout of a request | Quanto attendere per un singolo pezzo di parlato. |
| Restart the server after (pieces) | Per un server di sintesi che perde memoria e viene terminato dal sistema in un batch lungo: dopo questo numero di pezzi le richieste dopo il batch e poi quelle prima del batch vengono eseguite di nuovo a metà batch (arresto, avvio, caricamento), e il lavoro prosegue con un server pulito. 0 (il valore predefinito) non lo fa mai. Un server che muore viene riavviato comunque, qualunque sia questo valore; vedi [Risoluzione dei problemi](audiobook-server.md#troubleshooting). |
| Key of the requests around a batch | La chiave che le richieste prima e dopo un batch inviano come `Authorization: Bearer`. Viene conservata cifrata e non viene più mostrata (**Rimuovi la chiave** la cancella), così non deve essere scritta nelle intestazioni di ogni richiesta, dove sarebbe leggibile. Vuota: si usa la *Chiave API* qui sopra, ed è ciò che serve quando un unico proxy come LiteLLM gestisce tutto. Una richiesta che ha una propria intestazione `Authorization` la mantiene. |
| Narrator voice | Il narratore di un libro che non ha un cast. Un file di voce del server si scrive `predefined:Henry.wav`. |
| Precision | Solo Higgs: la precisione con cui il modello calcola. **fp32** (il valore predefinito) è la scelta sicura: su una scheda AMD **bf16** trasformava i pezzi in farfugliamenti, effetti sonori e voci sbagliate. bf16 richiede circa la metà della memoria grafica (circa 8 GB invece di 16) ed è più veloce dove funziona. |
| Send the text of the clip to Higgs | Solo Higgs, sperimentale: insieme alla clip viene inviato il [testo della clip](#voices-and-clips). Lascialo disattivato: nei test cambiava la voce. |
| Check the length of the pieces | Attivo per impostazione predefinita. Un pezzo molto più lungo del suo testo (4 s più 0,6 s per parola: il modello ha continuato a parlare, o ha emesso un suono al posto delle parole) viene rifatto con il seme successivo, fino a **Tentativi** volte; viene conservata la prima registrazione di lunghezza corretta, altrimenti la più breve. |
| Check the words with speech recognition | Disattivato per impostazione predefinita, attivo per DramaBox; richiede il [riconoscimento vocale](#speech-recognition). Dopo ogni batch ogni pezzo viene trascritto e confrontato con il suo testo. Un pezzo che si discosta per più del valore di **Max. word errors (%)** delle sue parole viene rifatto con il seme successivo e controllato di nuovo, fino a **Tentativi** giri; viene conservata la registrazione con meno parole sbagliate. La conversione indica quanti pezzi sono stati rifatti e quanti differiscono ancora. |
| Defaults of a segment | Temperatura, peso CFG, velocità e dimensione dei blocchi con cui parte un pezzo (lo studio può modificarli per un singolo pezzo). Higgs usa solo la temperatura, DramaBox nessuno di questi valori. |
| Before a batch, After a batch | Richieste eseguite attorno a ogni batch di parti (e a ogni campione), dentro il GPU lock. Liberare la scheda grafica e avviare il server di sintesi è compito del GPU lock; vedi [Una sola GPU per il modello e per la voce](audiobook-server.md#one-gpu-for-the-model-and-the-speech). Se vuote, non fanno nulla. |

**Prova la connessione** fa ciò che fa un batch: prende il GPU lock (così un server di sintesi fermo viene avviato), esegue le richieste prima di un batch, chiede al server se è raggiungibile e ha un modello caricato,
ed esegue le richieste dopo il batch. Senza un lock o senza richieste, si limita a interrogare il server.

Un libro con pezzi in un'altra scrittura (giapponese in un libro inglese) li invia al modello multilingue, se hai un backend
adatto, con la loro lingua; restano sul modello del libro se non ne hai uno (DramaBox parla solo inglese e li legge male). Un libro Higgs li mantiene: Higgs li legge da sé, con la stessa voce.
<a id="higgs-audio-v3-emotions-and-sounds"></a>

### Higgs Audio v3: emozioni e suoni

Con un backend **Higgs Audio v3 in ComfyUI** le etichette del modello linguistico si sentono. L'indirizzo del backend è il tuo ComfyUI
(con i nodi di TTS Audio Suite, vedi [Configurare il server vocale](audiobook-server.md#higgs-audio-v3-in-comfyui)).

- Il **modo di recitare** una battuta viene espresso a voce: triste, arrabbiato, gioioso, divertito, teso, spaventato, sorpreso, tenero, sarcastico, implorante, disperato,
  disgustato, eccitato, un sussurro o un grido. Un'intensità forte (0.8 e più) rende la battuta più espressiva, una debole (sotto 0.2) la fa leggere in modo neutro.
  Il narratore legge in modo neutro.
- Il modello linguistico può inserire nel parlato più **suoni** che per Chatterbox Turbo: laugh, chuckle, giggle, sigh, gasp, cough, clear throat,
  sniff, sneeze, groan, cry, sob, scream, pant, moan, hum e shush.
- Il programma legge anche la **narrazione attorno a ogni battuta** (in inglese) e dà alla battuta il suono che vi è nominato, quando il modello non ne ha messo nessuno:
  *"You look funny," she giggled.* ottiene una risatina, *She burst out laughing. "Careful!"* una risata, *a soft moan escaped her lips. "Yes..."* un gemito,
  *panting* oppure *out of breath* l'affanno, *cried quietly* oppure *burst into tears* il pianto. Ignora ciò che somiglia soltanto a un suono: *"Stop!" she cried.*
  (un'esclamazione), *moaned about the weather*, *the wind moaned*, *the floorboards groaned*, *stifled a giggle*, *didn't laugh*, e un suono che la narrazione
  attribuisce a un altro personaggio con nome. *"You look funny," he mocked her.* dà un tono sarcastico o divertito e nessun suono. La narrazione stessa viene letta così com'è scritta.
- **Il narratore viene sempre letto in modo neutro**: nessun suono e nessuno stato d'animo, anche per una battuta che il modello ha lasciato al narratore.
- Higgs non richiede una clip per ogni stato d'animo: basta una clip di una voce. Copia la registrazione della clip, quindi una clip pulita conta più che con Chatterbox
  ([Una buona clip](#a-good-clip)).
- Ogni pezzo viene prodotto da ComfyUI e la sua memoria viene svuotata subito dopo (qualche secondo a pezzo), cosa che evita il crash di alcune schede grafiche.
- Higgs spesso prosegue oltre l'ultima parola di un pezzo (un respiro, l'inizio di un altro suono) e la clip finisce nel mezzo, e si sente come
  un breve "whoosh" prima della pausa. Con **ffmpeg** l'estensione taglia quella coda e applica una dissolvenza in uscita a ogni pezzo; senza, i pezzi restano come li ha prodotti Higgs.
- Il modello Higgs Audio v3 è distribuito con una **licenza per la ricerca e non commerciale**: un audiolibro che vendi richiede una licenza di Boson AI.

<a id="dramabox-acted-emotions"></a>

### DramaBox: emozioni recitate

**DramaBox in ComfyUI** recita una battuta con più forza degli altri modelli: un grido, un singhiozzo nella voce, un sussurro tremante. Parla **solo inglese** e
il suo indirizzo è il tuo ComfyUI con i nodi di TTS Audio Suite, come per Higgs (vedi [Configurare il server vocale](audiobook-server.md#dramabox-in-comfyui)).

- A DramaBox si dice a parole come parlare. L'estensione scrive una breve indicazione prima di ogni pezzo e mette il testo tra virgolette:
  `A woman says angrily, "Get out."` Viene pronunciato solo ciò che sta tra virgolette. L'indicazione segue chi parla, il modo di recitare e l'intensità (sotto 0.2: semplicemente
  *says*); la vedi nel testo parlato del pezzo nello studio e puoi scriverne una tua, che resta poi come l'hai scritta.
- *A man*, *A woman* oppure *A person* deriva dal **Genere** dell'[attore](#actors) che si sente, o da ciò che l'etichettatura dice di un parlante senza nome. Impostalo
  sui tuoi attori. Il narratore viene sempre letto in modo uniforme.
- Non ci sono **suoni**: un tag di suono, come una risata, viene omesso.
- Servono voci create da una **clip**, di cui usa i primi 10 secondi, oppure una voce della suite.
- A volte dice qualcosa che non è nel testo, per lo più prima della prima parola. Per questo **Controlla le parole con il riconoscimento vocale** è attivo per un backend
  DramaBox e fa rifare un pezzo simile; configura il [riconoscimento vocale](#speech-recognition): senza, non viene controllato nulla.
- Le sue clip iniziano e finiscono con silenzio, un fruscio o respiri. Con **ffmpeg** l'estensione li taglia; senza, restano.
- Una battuta lunga viene prodotta in più pezzi più brevi con la stessa indicazione e poi unita.
- **Licenza:** la LTX-2 Community License. Un'azienda con un fatturato annuo di 10 milioni di dollari USA o più ha bisogno di una licenza a pagamento, ciò che pubblichi deve
  dichiarare che è generato da una macchina, e non puoi imitare una persona senza il suo consenso. Leggi la licenza prima di pubblicare un audiolibro realizzato con questo modello.

<a id="dramabox-for-the-emotional-lines-only"></a>

#### DramaBox solo per le battute emotive

Un libro può usare due motori. Quando hai un backend DramaBox e un altro backend è in uso, scegli quello DramaBox in **Backend per i dialoghi emotivi** sotto
*Backend in uso*. DramaBox allora recita una battuta quando valgono tutte queste condizioni; il backend in uso legge tutto il resto:

- la pronuncia un personaggio, non il narratore;
- ha un modo di recitare diverso da neutral o calm, con un'intensità di 0.4 o più, quindi la parte deve essere etichettata;
- è in alfabeto latino e non contiene alcun suono;
- la voce di chi parla è una clip.

Non usarlo per un libro in una lingua diversa dall'inglese. Una conversione produce prima tutti i pezzi di un motore e poi quelli dell'altro, così la scheda grafica cambia
modello una sola volta in un lotto, non a ogni battuta. Le parti già annotate mantengono i loro motori finché non le annoti di nuovo.

<a id="speech-recognition"></a>

### Riconoscimento vocale

Il **Riconoscimento vocale** trascrive ciò che dice una battuta. Controlla i pezzi di un lotto (quando un backend ha **Controlla le parole con il riconoscimento vocale**) e riconosce il [testo di una clip vocale](#voices-and-clips). Scegli dove viene eseguito:

| Impostazione | Cosa fa |
|---|---|
| Riconoscimento vocale | **ComfyUI (Granite ASR)**: il modello vocale Granite di TTS Audio Suite nel tuo ComfyUI (l'indirizzo è quello di ComfyUI). **Compatibile OpenAI (whisper)**: qualsiasi server con `/v1/audio/transcriptions`, come un server whisper (faster-whisper, speaches) o l'API di OpenAI. |
| Indirizzo, Api key | L'indirizzo di ComfyUI, o la base dell'API (con o senza `/v1`); la chiave viene salvata cifrata. Indirizzo vuoto: nessun riconoscimento vocale. |
| Blocco GPU | Il [blocco GPU](../administration/gpus.md) che usa il riconoscimento. Su una sola scheda con Higgs in fp32, dagli un blocco proprio i cui passaggi riavviano ComfyUI: ComfyUI tiene il modello vocale nella memoria del server, e caricare il riconoscimento accanto a esso ha esaurito la memoria del server. |
| Modello del riconoscimento | Vuoto: `granite-speech-4.1-2b` per ComfyUI, `whisper-1` per quello compatibile OpenAI. |
| Timeout, Il server è su questa macchina o sulla mia rete | Come per un backend. |

**Prova la connessione** verifica che ComfyUI abbia i nodi, o che il server risponda. I pezzi di un lotto vengono controllati dopo il lotto, quando il server vocale
viene restituito, così il riconoscimento e il modello vocale non hanno mai bisogno della scheda nello stesso momento.
<a id="cleanup-of-clips"></a>

### Pulizia delle clip

**Pulizia delle clip** ripulisce una clip di riferimento su un ComfyUI con la [TTS Audio Suite](audiobook-server.md#higgs-audio-v3-in-comfyui) (la stessa
che serve per Higgs). Il risultato è una nuova **versione** della clip in [Voci e clip](#voices-and-clips); la clip originale resta.

| Impostazione | Cosa fa |
|---|---|
| Address, Api key | L'indirizzo di ComfyUI; la chiave è conservata cifrata. Indirizzo vuoto: nessuna pulizia. |
| GPU lock | Il [GPU lock](../administration/gpus.md) che la pulizia utilizza. Assegnale un lock a parte, non quello del parlato né quello del riconoscimento vocale, i cui passaggi riavviano ComfyUI, in modo che i modelli di pulizia non siano mai caricati accanto al modello vocale. |
| Timeout, The server is on this machine or on my network | Come per un backend (il timeout vale per una singola pulizia, 10 minuti per impostazione predefinita: ComfyUI scarica un modello la prima volta che lo si usa). |
| Cleanup | Le pulizie (preset) tra cui scegliere in Voci e clip, per nome. Ognuna è un elenco di passaggi eseguiti uno dopo l'altro. **Pulizie predefinite** ripristina quelle fornite di serie. |

Un passaggio può essere uno dei seguenti:

- **Modello di separazione**: un modello della suite che divide l'audio in due parti, quella *estratta* e quella *restante*, e ne conserva una. Quale
  parte contenga la voce dipende dal modello: un modello per le voci (`MelBandRoformer`) estrae la voce, mentre un modello di denoise o de-reverb estrae il rumore o la
  stanza, quindi si conserva la parte restante. **Aggressiveness** (da 0 a 20) decide quanto viene tolto.
- **Voice fixer**: ripristina una voce degradata (un telefono, una vecchia registrazione). Cambia il suono della voce più di quanto faccia una separazione.
- **ffmpeg (qui)**: il filtro di **Pulisci con ffmpeg**, eseguito dall'applicazione tra i passaggi su ComfyUI.
- **Normalizza il volume (qui)**: alza (o abbassa) il livello della clip fino al volume indicato (per impostazione predefinita -18 LUFS, come per l'audiolibro), con
  ffmpeg nell'applicazione. Cambia solo il livello, mentre i picchi restano al di sotto della saturazione. Mettilo per ultimo, dopo i passaggi che tolgono qualcosa (lasciano
  la voce più debole). Una pulizia composta solo da questo passaggio (e dal filtro ffmpeg) non usa ComfyUI né il suo GPU lock.

Le pulizie fornite di serie: *Voice from music* (la voce estratta da un film o da una canzone), *Remove noise*, *Remove echo* (la stanza e l'eco),
*Raise a quiet voice* (solo il passaggio del volume), *Restore the voice* e *Film or game clip* (la voce separata dalla musica, poi la stanza, poi il rumore: togliere prima il rumore faceva risaltare la stanza
di una clip di film). *Remove echo* richiede una correzione in alcune configurazioni di ComfyUI, vedi [il server vocale](audiobook-server.md#higgs-audio-v3-in-comfyui). **Prova la connessione** verifica che ComfyUI abbia i nodi e riempie l'elenco dei modelli con quelli del tuo
server. I modelli vengono scaricati da ComfyUI la prima volta che una pulizia li usa.

<a id="shared-speech-servers"></a>

### Server vocali condivisi

In un'installazione con più utenti l'amministratore può tenere dei server vocali per tutti, così che una macchina con GPU sia configurata una sola volta e nessuno debba inserire un indirizzo o una chiave. L'amministratore lo fa nello stesso pannello (le ultime sezioni, visibili solo agli amministratori): **Server vocali condivisi** apre una finestra con gli stessi campi di un backend personale, più la scelta di chi può usarlo: **tutti gli utenti**, oppure gli utenti scelti nell'elenco. Un interruttore, **Gli utenti possono aggiungere server vocali propri**, stabilisce se i backend indicati sotto sono ancora consentiti.

Cosa ottieni:

- **Backend in uso** in cima al pannello elenca i server condivisi che puoi usare (contrassegnati con *(shared)*) e i tuoi. La finestra *Converti in audio* e lo studio usano quello che scegli; lo usano anche i comandi.
- Di un server condiviso vedi solo il nome, mai l'indirizzo, le chiavi o le richieste. I lotti di tutti gli utenti su uno stesso indirizzo di server si aspettano a vicenda, così due utenti non possono avviare la stessa GPU due volte.
- Quando l'amministratore ti toglie un server, un lavoro che lo indica ancora viene rifiutato; scegline un altro.
- Quando l'amministratore disattiva i tuoi server personali, il pannello lo segnala. Quelli che avevi aggiunto vengono conservati e tornano in uso se l'interruttore viene riattivato.
- La *Voce narrante* di un server condiviso dovrebbe essere un file vocale del server (`predefined:Henry.wav`): una clip di riferimento è una risorsa di un solo utente e gli altri non possono leggerla. Le voci dei tuoi attori funzionano come sempre.

<a id="actors"></a>

### Attori

Un **attore** è una tua voce: una clip di riferimento (una delle tue [risorse](../resources.md) audio, oppure una nuova caricata qui) o un
file vocale del server, con voci proprie per un **umore** (un sussurro, un grido) o una **lingua** (una clip che parla
giapponese). La lingua ha la precedenza sull'umore, e se non c'è una voce per essi legge la voce dell'attore. I tuoi attori sono conservati nel
tuo account; qualsiasi libro può assegnare un attore al proprio narratore e ai propri personaggi.

Un attore può avere uno **slogan**, una breve nota tua: il personaggio che interpreta, un libro, *voce profonda e antica*, qualsiasi etichetta che ti aiuti a
scegliere quello giusto. I selettori di un attore (le impostazioni, il cast) lo mostrano sotto il nome, e *Voci e clip* lo mostra sotto il nome nell'
elenco degli attori. Nel cast, scrivi nella casella di un attore per trovarlo da una parte del nome o dello slogan.

**Genere** indica se la voce è maschile o femminile. [DramaBox](#dramabox-acted-emotions) lo riceve a ogni riga; gli altri modelli non ne hanno bisogno.

**Anteprima** accanto a una voce (nell'attore, nelle impostazioni e nel cast) fa pronunciare alcune frasi con quella voce (una breve, nella lingua della voce, per una lingua) e la riproduce; quando la GPU è occupata da qualcos'altro, il GPU lock carica prima il server vocale. La freccia accanto offre altri campioni: **con suoni** (un sospiro, una risata, un respiro affannoso) per i modelli che li pronunciano (Chatterbox Turbo, Higgs Audio v3), e per Higgs e DramaBox ogni **umore** dell'etichettatura (triste, sussurrato, sarcastico...). Quando la voce è una clip, il pulsante con il file audio riproduce subito la
**clip di riferimento** così com'è conservata (nessun server vocale, nessuna GPU). Gli attori sono elencati per nome.

Ogni campione occupa la GPU solo per sé. La GPU resta caricata con il server vocale dopo un campione, così i campioni successivi arrivano subito, finché una richiesta del modello linguistico (o di un altro server) non ha bisogno della GPU.

![Un attore con una voce per un umore](../../images/plugin-audiobook-actor.png)
<a id="voices-and-clips"></a>

### Voci e clip

**Voci e clip** (accanto agli attori) è un'unica finestra per i tuoi attori e le clip da cui vengono clonate le loro voci. Ha tre schede, affiancate all'inizio: **Attori**, **Clip** e **Clip**. Trascina una scheda per metterla accanto, sotto o insieme a un'altra; la finestra si riapre come l'hai lasciata.

- **Attori**: ciascuno con la sua voce, quante altre voci (stati d'animo, lingue) ha e la qualità peggiore delle sue clip; aggiungi, modifica o elimina un attore.
  Il mirino di un attore la cui voce è una clip seleziona quella clip in **Clip**, aprendo le cartelle che la contengono.
- **Clip**: le tue clip in **cartelle** (per esempio una per personaggio), con le **versioni** create da una clip sotto di essa, ciascuna con la sua durata, la sua **qualità** e dove viene usata (attori, con lo stato d'animo o la lingua, e i narratori dei tuoi backend). **Aggiungi una clip** ne carica una.
  Le cartelle partono chiuse; ciò che apri resta aperto finché la finestra è aperta, anche dopo la modifica di una clip.
  - Spunta le clip (le cartelle non hanno la casella) per lavorare su più clip insieme. **Unisci** crea una nuova clip dalle clip spuntate, una dopo l'altra, nell'ordine della lista, senza pause tra l'una e l'altra: un riferimento più lungo ottenuto da brevi registrazioni di una voce. Prende il nome dalle clip unite, va nella loro cartella se la condividono e riceve i loro testi quando ciascuna ne ha uno; le clip spuntate restano. Le clip wav dello stesso formato vengono unite così come sono; le clip mp3 o i wav di formati diversi richiedono ffmpeg. **Elimina i selezionati** elimina le clip spuntate dopo una conferma; una clip ancora in uso resta, e il messaggio la nomina.
- **Clip**: la clip selezionata.
  - **Nome** e **Cartella**: rinomina la clip (il file mantiene il suo nome) e la mette in una cartella, una nuova scrivendone il nome. Una versione resta nella cartella della clip da cui è stata creata e indica da che cosa e come è stata creata.
  - La sua **forma d'onda**: fai clic per posizionare il cursore di lettura e **Riproduci**, oppure trascina sopra di essa per selezionare un intervallo (i campi **Da** e **A** lo seguono, al centesimo di secondo, e la selezione segue i campi). La lente d'ingrandimento ingrandisce la selezione per un margine preciso, l'altra mostra di nuovo l'intera clip. **Riproduci la selezione** riproduce l'intervallo, **Ascolta intorno al taglio** riproduce un secondo e mezzo per lato senza l'intervallo: come suona la clip quando l'intervallo viene tagliato.
  - **Scarica** la clip (con il nome della clip e della sua versione), leggi che cosa non va, **Sostituisci...** la clip oppure **Elimina** la clip (solo quando nulla la usa; le sue versioni risalgono alla clip da cui è stata creata).
  - **Pulisci con ffmpeg** crea una versione con meno fruscio e ronzio costanti. Non rimuove musica, effetti o altre voci.
  - **Pulisci con l'IA** crea una versione con la [pulizia](#cleanup-of-clips) scelta su ComfyUI. Viene eseguita in background: puoi continuare a lavorare, e un messaggio avvisa quando la versione è pronta.
  - **Taglia** crea una versione con solo l'intervallo selezionato della clip (**Tieni questa parte**) oppure senza di esso (**Taglia questa parte**), per un suono che nessuna pulizia rimuove: un animale, un colpo di tosse, una porta. Le giunzioni sono sfumate per non fare clic. Una clip wav viene tagliata senza ffmpeg, un mp3 lo richiede.
  - **Usa questa versione** mette una versione dovunque venga usata la clip da cui è stata creata. Le parti vengono rifatte con la nuova voce, e la vecchia clip resta finché non la elimini.
  - **Prova la voce**: scrivi un testo e premi **Pronuncia**: il backend in uso lo dice con questa clip esattamente come scritto (senza etichette, senza suoni aggiunti), con il **Seed** che indichi (vuoto: 42, quello delle conversioni), e lo riproduce. L'icona ⓘ elenca i tag che il modello del backend legge, nella sua sintassi (`[cough]` per Chatterbox Turbo, `<|sfx:cough|>` o `<|emotion:sadness|>` per Higgs); un clic ne inserisce uno nel testo. Occupa il blocco GPU del backend e compare tra i lavori come una conversione. Anche la pulizia e il riconoscimento di una clip sono lavori.
  - **Testo della clip**: le parole pronunciate nella clip. Scrivile, oppure premi **Riconosci** perché il [riconoscimento vocale](#speech-recognition) le trascriva, correggile e premi **Salva**. La finestra dell'attore mostra lo stesso campo per la clip della voce dell'attore. Una versione e una sostituzione ereditano il testo. A Higgs viene fornito solo quando il backend lo invia (disattivato per impostazione predefinita).
- **Sostituisci...** mette un'altra clip, una delle tue o una che carichi lì, dovunque la clip sia usata.

I selettori di una voce (l'attore, il narratore di un backend) mostrano una clip come *cartella / clip › versione*.

<a id="a-good-clip"></a>

#### Una buona clip

Un modello vocale copia la **registrazione**, non solo la voce: la stanza, un fruscio, la musica sotto una scena di un film tornano in ogni battuta, spesso come un lieve «fruscio» sotto le parole che nessun filtro applicato al risultato rimuove. Quindi:

- Usa una registrazione pulita di un solo parlante con vere pause (il campione di un doppiatore, una lettura fatta a casa in una stanza silenziosa), da 12 a 30 secondi. Una clip tagliata da un film o da una serie è il caso peggiore.
- I giudizi di qualità sono misurati dalla clip: **Pulita** (le pause sono almeno 45 dB sotto il parlato), **Discreta** (da 35 a 45 dB, oppure più lunga di 30 s, cosa che Chatterbox taglia), **Scarsa** (suono di fondo, sotto i 35 dB; distorta; più breve di 8 s). Una clip che non è pulita viene segnalata quando la aggiungi.
- Un modello di separazione mantiene ciò che suona come una voce: il verso di un gufo o il canto di un uccello restano (nel test con diversi modelli). Taglia un suono simile con **Taglia**.
- Pulisci una clip con l'IA ([Pulizia delle clip](#cleanup-of-clips)): nel test la pulizia *Film or game clip* ha portato una clip con fruscio, ronzio ed eco da *Scarsa* a *Pulita* (le pause sono passate da 38 a 89 dB sotto il parlato). Ascolta la versione prima di usarla: un modello di separazione può anche portare via un respiro o la fine di una parola dolce. La pulizia con ffmpeg abbassa solo un rumore costante: su una clip di un film ha guadagnato circa 3 dB e la clip è rimasta *Scarsa*.
- Senza ComfyUI, pulisci una clip a mano: la riduzione del rumore di [Audacity](https://www.audacityteam.org/) con un profilo del rumore preso da una pausa della clip, oppure un rimuovitore vocale come [Ultimate Vocal Remover](https://github.com/Anjok07/ultimatevocalremovergui) per una clip con musica.

<a id="converting-new-parts-by-itself"></a>

### Convertire automaticamente le nuove parti

*Converti automaticamente le nuove parti in audio* è l'impostazione predefinita per tutti i tuoi libri; vedi [Conversione automatica](#automatic-conversion).
<a id="the-cast-and-the-pronunciation-of-a-book"></a>

## Il cast e la pronuncia di un libro

Entrambi sono conservati insieme al libro (viaggiano nel suo backup) e si modificano dalla finestra **Converti in audio**.

Il **cast** stabilisce chi legge: un attore per il **narratore**, uno per gli **altri parlanti** (chiunque il modello nomini e il cast non abbia; se è vuoto, legge il narratore) e uno per ogni **personaggio**. Un personaggio ha un nome e altri nomi con cui il testo può chiamarlo (*Tom* per *Tomáš Novák*), separati da virgole; una battuta viene assegnata al personaggio quando corrispondono il suo nome, uno degli altri nomi, o una parola del nome che nessun altro personaggio condivide, senza distinguere tra maiuscole e minuscole e ignorando gli accenti. **Aggiungi i personaggi del libro** riempie l'elenco a partire dal punto di vista e dai personaggi presenti nelle parti.

![Il cast di un libro](../../images/plugin-audiobook-cast.png)

I **Parlanti senza nome** (la guardia, il locandiere, la ragazza alla finestra) possono avere ciascuno una voce propria a partire da una o due registrazioni. Date al cast degli attori di base: **Altri uomini**, **Altre donne** e, se volete, **Bambini** (se è vuoto: la voce delle donne, più acuta). L'etichettatura indica allora anche il genere e l'età di ogni parlante che il cast non nomina, e ciascuno di essi parla con una *variazione* della registrazione di base della sua categoria: un po' più acuta o più grave, con formanti diversi, più veloce o più lenta, più scura o più brillante. Un ragazzo adolescente riceve la voce degli uomini, un'adolescente e un bambino quella delle donne, un parlante anziano una voce più grave e più lenta. La variazione deriva dal nome del parlante e dal libro, quindi lo stesso parlante ha la stessa voce in ogni capitolo e a ogni esecuzione. Se lasciate vuoti tutti e tre i campi, ogni parlante senza nome è letto da **Altri parlanti**, come prima.

I parlanti incontrati finora sono elencati sotto le voci di base con il genere e l'età che hanno ricevuto la prima volta (una parte successiva non li modifica). Potete correggere il genere o l'età, ascoltare il parlante, dargli **un'altra variazione** (il dado) oppure toglierlo dall'elenco. Un parlante modificato viene rifatto la volta successiva in cui le parti vengono convertite.

Una variazione richiede **ffmpeg** con il filtro *rubberband* sul server (i pacchetti di Debian e Ubuntu, che l'immagine Docker installa, di norma lo includono; `ffmpeg -filters | grep rubberband` mostra se il vostro lo ha). Ogni variazione viene creata una sola volta, la prima volta che serve, e conservata come copia nascosta della sua registrazione, quindi viaggia con i vostri backup. Senza ffmpeg il cast lo segnala: i parlanti senza nome condividono la voce di base della loro categoria, e le variazioni già create vengono comunque usate. Una variazione modifica soltanto una registrazione vostra; un attore la cui voce è una voce del server vocale viene usato così com'è.

La **Pronuncia** è il modo in cui il testo viene scritto *per la voce*; il libro in sé non viene mai modificato. Il **dizionario** sostituisce parole intere (le maiuscole contano) con ciò che si deve dire al loro posto: una trascrizione per un nome o una parola inventata, oppure una lettura in kana per il giapponese. Per un libro in inglese le regole leggono ad alta voce anche altre cose: numeri, ordinali, anni, orari, importi di denaro e abbreviazioni come parole, un titolo che è soltanto un numero come *Chapter four. The Arch* (la parola prima del numero è vostra), i segni markdown come `*` vengono eliminati, e un'interruzione di scena (`***`, `---`) non viene letta ma diventa una pausa più lunga. Disattivate le regole per un libro in un'altra lingua; il dizionario continua ad applicarsi. **Prova un testo** mostra come verrà letto un pezzo di testo. Un pezzo il cui testo parlato cambia viene rifatto, gli altri vengono conservati.

![La pronuncia di un libro](../../images/plugin-audiobook-pronunciation.png)
<a id="converting-a-book"></a>

## Convertire un libro

*Menu degli strumenti dell'editor della storia (il pulsante con gli ingranaggi) → **Converti in audio***.

![La finestra prima dell'avvio](../../images/plugin-audiobook-convert.png)

1. Scegli il **backend** e premi **Carica**: vengono elencate le parti con testo del ramo attivo (la prima è la numero 1) con lo stato di ciascuna:
   *Non generato*, *Etichettato* (le etichette del modello sono salvate, ma non c'è ancora l'audio), *Generato* (con un pulsante di riproduzione e uno di download) oppure
   *Generato (il testo è cambiato)* (l'audio è stato creato da un testo più vecchio e viene rifatto); a una parte che lo studio segna come finale viene aggiunto *(finale)*.
2. Lascia disattivata l'opzione **Label the parts with a language model** per la versione semplice: il narratore legge ogni paragrafo. Attivala se vuoi che
   il modello decida chi pronuncia ogni battuta, in che modo (con calma, sussurrando, gridando...) e dove sta bene un tag sonoro, e che il cast fornisca le
   voci. Viene scelto il modello del libro; se preferisci, sceglierne un altro. Prima le parti vengono etichettate, poi lette. Una parte che ha già etichette per il suo testo viene letta
   con quelle anche quando la casella è disattivata (il modello non viene interpellato), quindi rieseguire un libro etichettato senza la casella non trasforma i suoi dialoghi in semplice narrazione; **Rimuovi le etichette** è il modo per chiedere una narrazione semplice o nuove etichette.
3. Seleziona le parti (la casella nell'intestazione le seleziona tutte) e **pianifica** che cosa farne; la colonna **Piano** lo mostra e per ora non viene fatto nulla:
   **Genera** (crea ciò che manca; una parte aggiornata non viene rifatta), **Rigenera** (elimina l'audio, rimuove le etichette, genera),
   **Elimina l'audio** (i pezzi e l'audio unito della parte; le etichette restano), **Rimuovi le etichette** (al prossimo rifacimento della parte il modello viene interpellato di nuovo),
   **Cancella il piano**. I passaggi si sommano su una parte (Elimina l'audio e Rimuovi le etichette senza Genera si limitano a ripulire); una parte segnata come finale resta fuori da ogni piano.
4. **Avvia** esegue il piano. Se il piano elimina audio o etichette, prima chiede conferma. Ciò che deve essere generato finisce nella tua coda, che prosegue quando chiudi la finestra
   e quando lasci la pagina; una parte che attende o è in esecuzione nella coda resta fuori da un piano. Lo stato, i pezzi creati finora e il messaggio del lavoro compaiono nella riga della parte.
   Mentre il modello etichetta una parte, la sua riga dice *Labelling pieces 17-32 of 120* (il modello riceve richieste per circa 16 pezzi alla volta); **fai clic sullo stato** di una parte etichettata per leggere, per ogni richiesta, il
   ragionamento del modello e la sua risposta, man mano che arrivano. Quando l'etichettatura della parte termina (anche se fallisce o viene interrotta) tutto viene conservato con la parte, ogni esecuzione dopo quelle precedenti;
   puoi rileggerlo, o eliminarlo, con **Ragionamento** nello studio. Nuove etichette e nuovo audio non lo toccano, e si trova nei backup e nelle esportazioni del libro insieme all'audio.

![La coda: i pezzi creati finora e un download quando una parte è completata](../../images/plugin-audiobook-queue.png)

Come viene creata una parte, così sai che cosa aspettarti:

- Il testo viene **suddiviso dal programma**, mai dal modello, in pezzi di narrazione e pezzi di discorso diretto (tra virgolette doppie dritte o
  curve, oppure tra parentesi angolari giapponesi; un titolo è narrazione). Il modello si limita a *etichettare* i pezzi numerati. Un testo
  con tag sonori viene usato solo se è il pezzo con i tag aggiunti e nient'altro modificato, quindi il modello non può mai cambiare il tuo libro.
- **Chi pronuncia un pezzo lo decide il modello per il discorso diretto; la narrazione spetta al narratore.** Una lettera, un biglietto, un messaggio o i pensieri di un personaggio non hanno virgolette, quindi il
  programma li considera narrazione. Un pezzo di questo tipo è letto dal personaggio (la voce del cast) solo quando **inizia in corsivo** (`*...*` o `_..._`) e il modello indica il
  personaggio, in base al contesto (una firma, «la scrittura era inconfondibile»). La narrazione in terza persona, anche quando è raccontata dal punto di vista di un personaggio («Lei guardò Percy
  attraversare la stanza»), è sempre del narratore: il programma ignora un personaggio che il modello assegna a un pezzo senza corsivo. Anche i corsivi per enfasi, suoni o parole straniere sono
  narrazione. Le parole sono sempre le tue.
- **L'istruzione per il modello è un template che puoi modificare.** *Settings → Extension Settings → Audiobook Settings → Labelling prompt* è il tuo valore predefinito; un libro (scheda *Prompts* →
  *Extension Settings* → *Audiobook*) o una cartella può averne uno proprio. Vuoto significa quello della cartella superiore, poi il tuo, poi quello incorporato. Si scrive come gli altri
  [prompt](../books/prompts.md): le variabili sono `{{characters}}`, `{{deliveries}}`, `{{tags}}` e `{{wordsPerTag}}`, e il popover dei suggerimenti ha **Inserisci il template predefinito**. Un'istruzione
  modificata fa sì che le etichette delle parti vengano richieste di nuovo al prossimo rifacimento.
- **Il volume delle parti viene livellato** quando è installato il programma ffmpeg (lo stesso che crea il file `.m4b`): l'audio unito di ogni parte viene portato a un unico livello di volume
  (EBU R128, lineare, così la dinamica resta; **-18 LUFS** a meno che tu non lo cambi in *Settings → Extension Settings → Audiobook Settings*, dove puoi anche disattivarlo). I pezzi
  restano come li ha creati il server, viene livellata solo la parte unita, così un audiolibro non cambia di livello da una parte all'altra. Le **parti create prima** non vengono toccate finché
  non le converti di nuovo: in quel caso vengono unite di nuovo dai pezzi conservati e livellate, senza chiedere nulla al server vocale (e nemmeno scaricare il modello linguistico). Disattivando il
  livellamento, le parti già livellate restano così come sono. Se ffmpeg fallisce per una parte, questa conserva il suo audio com'era e il risultato lo segnala.
- Tutte le parti di un clic vengono create in **un unico lotto per modello vocale**: le richieste che precedono il lotto vengono eseguite una volta, poi vengono letti tutti i pezzi,
  poi le richieste che seguono il lotto vengono eseguite una volta. È ciò che evita alla scheda grafica di cambiare modello a ogni parte.
- Ogni pezzo viene **conservato in base al suo contenuto** (testo, voce, modello, lingua, impostazioni, seed). Una parte già aggiornata non costa
  nulla, un paragrafo modificato è l'unico pezzo rifatto, e una parte fallita conserva i pezzi già creati quando premi
  **Riprova**.
- I pezzi vengono uniti con pause che dipendono dalla loro posizione (dopo un titolo, tra paragrafi, prima di *disse lui*) in un unico mp3 per
  parte, conservato con la parte.
- Mentre è in corso una tua generazione, la lettura attende, così il modello linguistico non viene scaricato mentre lo usi.
- Una parte che hai segnato come **finale** nello studio viene lasciata stare, e la finestra indica quante erano.
- **L'intero audiolibro** unisce tutte le parti con audio aggiornato in un unico mp3 con un segnacapitolo per ogni parte e mostra un link di download sotto l'elenco (le parti escluse vengono nominate). Lo stesso file è il formato di esportazione *one mp3 with chapter marks*.
- **Interrompi tutto** annulla le parti in attesa e ferma subito quella in esecuzione: la richiesta al modello linguistico (l'etichettatura) o al server vocale (il pezzo in lettura) viene abbandonata, senza aspettarla. Un lotto interrotto prima di iniziare non invia le richieste che lo precedono, quindi il modello linguistico resta caricato. Una parte i cui pezzi erano stati tutti creati prima dell'interruzione ottiene comunque il suo audio (viene solo unito); le altre conservano i pezzi che hanno, e la prossima esecuzione crea solo quelli mancanti. **Scarica** fornisce l'mp3 di una parte completata.
<a id="the-audiobook-studio"></a>

## Lo Studio dell'audiolibro

*Menu Strumenti → **Studio dell'audiolibro*** (la voce del brano selezionato, con un'anteprima, si trova accanto al suo interprete) è il luogo in cui si realizza l'audiolibro definitivo, una parte alla volta: si vede il copione, lo si modifica, si ascolta un
brano e si crea la parte.

![Lo studio con un intervento selezionato](../../images/plugin-audiobook-studio.png)

- Mentre la parte viene annotata o realizzata, una barra indica che qualcosa è in corso e i pulsanti che avvierebbero altro lavoro restano in attesa.
- **Annota** crea il copione della parte (con il modello linguistico, se lo richiedi, altrimenti con il narratore) e mostra i brani in una
  tabella: interprete, intonazione, intensità, il testo parlato e un segno per i brani che hai modificato. Mentre è in corso, accanto compare un pulsante **Interrompi / Ferma** che termina la richiesta al modello linguistico.
- **Ragionamento** mostra ciò che il modello linguistico ha detto ogni volta che ha etichettato la parte (la data dell'esecuzione e i brani di ciascuna richiesta, il suo ragionamento e la sua risposta), così puoi vedere perché una battuta è stata assegnata a un interprete o ha ricevuto un'intonazione. **Elimina il ragionamento** lo rimuove da lì; le etichette e l'audio restano.
- Seleziona un brano per modificarne l'**interprete**, il **testo parlato**, l'**intonazione**, l'**intensità** (l'esagerazione della voce, per i modelli
  che ne hanno una; su Higgs l'intonazione e l'intensità sono i segni come `<|emotion:sadness|>` all'inizio del testo parlato, su DramaBox la direzione prima del discorso tra virgolette, che li seguono quando li modifichi), la **lingua**, il **seed**, la **pausa dopo** il brano. **Applica** conserva la modifica e **blocca** il brano: una nuova annotazione lascia invariato un brano bloccato.
  **Sblocca** lo restituisce all'annotazione. *La richiesta che riceve il server vocale* mostra la richiesta esatta.
- **Ascolta** crea l'audio di un brano (solo di quel brano, il server vocale viene avviato per lui); **Un altro take** lo crea di nuovo con un nuovo
  seed, e i **take** vengono conservati così puoi scegliere quello che preferisci (*Usa questo take e ascoltalo*). Una buona voce dipende spesso
  dal seed.
- **Crea la parte da questo copione** unisce i brani così come sono, senza una nuova annotazione.
- Lo **stato** della parte è *bozza*, *rivista* o *finale*. Una parte finale non viene annotata o convertita di nuovo, e l'esportazione può essere
  limitata alle parti finali.

<a id="exporting"></a>

## Esportazione

L'audiolibro è un formato di *Esporta la storia* del libro: **Audiolibro (un mp3 per capitolo, in uno zip)**, **Audiolibro (un mp3 con i segni dei capitoli)** e, quando ffmpeg è installato, **Audiolibro (un m4b con capitoli)**. Sono composti dall'audio delle parti che
sono aggiornate: una parte che non ha audio, o ha un audio più vecchio del suo testo o del suo copione nello studio, viene esclusa e la finestra
lo indica. I file mp3 contengono tag ID3 (il titolo del libro, il capitolo, la traccia), e il file unico ha
segni dei capitoli che lettori come VLC e la maggior parte delle app per audiolibri mostrano; lo zip contiene una playlist. La casella **Audiolibro: solo le parti contrassegnate come finali**
limita l'esportazione alle parti che hai concluso nello studio.

L'**m4b** è il formato richiesto da Apple Books e dalla maggior parte delle app per audiolibri sui telefoni: audio AAC (64 kbit/s, sufficiente per il parlato) in un contenitore MP4 con i capitoli, il titolo, l'autore e il genere. Lo crea ffmpeg, quindi il formato viene
offerto solo su un server che ha ffmpeg. L'audio memorizzato come mp3 viene codificato una seconda volta; l'audio memorizzato come wav viene codificato una sola volta.

<a id="how-the-audio-is-stored"></a>

### Come viene memorizzato l'audio

Lo sceglie un amministratore per l'intera installazione in *Settings → Extension Settings → Audiobook Settings* (l'ultima sezione, visibile solo agli amministratori):

- **mp3** (predefinito): leggero, unito senza decodificatore, non richiede ffmpeg. L'm4b è un secondo passaggio con perdita.
- **wav**: senza perdita, circa dieci volte più grande (un'ora di parlato occupa circa 170 MB), richiede ffmpeg. I brani vengono richiesti al server vocale come wav e uniti come wav; il browser lo riproduce così com'è;
  le esportazioni mp3 e zip vengono codificate da ffmpeg (96 kbit/s) e l'm4b viene codificato una sola volta.

La scelta vale per ciò che viene creato da quel momento in poi. Le parti create prima conservano il loro audio e vengono interpretate così come sono; una parte di entrambi i tipi (un brano bloccato dello studio di prima) viene unita come wav, e un'esportazione di
parti di entrambi i tipi funziona, ma richiede ffmpeg.

Un'esportazione dell'intero libro viene creata a partire dai file memorizzati delle parti in file temporanei del server e scaricata da lì, quindi la sua
lunghezza non è limitata dalla memoria dell'applicazione, ma la cartella temporanea ha bisogno di spazio per circa il doppio dell'audio del libro (con il wav,
circa 350 MB all'ora) mentre viene creata.

![La finestra di esportazione con i formati dell'audiolibro](../../images/plugin-audiobook-export.png)

<a id="automatic-conversion"></a>

## Conversione automatica

Un libro può creare da solo l'audio di una nuova parte, non appena la parte è finale: dopo l'annotazione automatica, la nuova stesura e le
traduzioni se il libro le prevede, come ultimo passaggio di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part)
(nel pannello delle esecuzioni finché l'audio non è pronto; il suo pulsante **Interrompi / Ferma** toglie la parte dalla coda). È **disattivata** per impostazione predefinita. Sceglila nella scheda *Prompt* del libro sotto le impostazioni delle
estensioni, per una cartella di libri, o per tutti i tuoi libri nelle impostazioni dell'audiolibro; vale quella più vicina:

- **No**,
- **Sì: il narratore legge la parte**,
- **Yes: labelled by the model of the book, the cast gives the voices**; un libro senza un modello ottiene la semplice narrazione, e ne vieni informato.

![L'impostazione in un libro](../../images/plugin-audiobook-auto.png)

La parte entra nella tua coda, con il cast e la pronuncia del libro. Una notifica ti dice che è in coda e un'altra che il suo
audio è pronto o è fallito; compaiono solo nella pagina che ha avviato la generazione, il lavoro si trova comunque nella finestra *Converti in audio*.

<a id="listening"></a>

## Ascolto

Un libro pubblicato (o il lettore) che ha parti con audio ottiene una barra del player: riproduzione, pausa, stop, la velocità, la parte che si sta ascoltando evidenziata nel testo. Parte dalla selezione o
dalla prima parte in vista, riproduce le parti in ordine e carica la successiva mentre quella corrente è in riproduzione, e i controlli multimediali del dispositivo conoscono il libro. L'audio creato da un testo più vecchio di una parte
non viene proposto. L'audio viene servito al proprietario del libro e, finché il libro è pubblicato, a chiunque possa aprirlo; un libro ritirato dalla pubblicazione smette di essere servito subito (alla parte successiva che il player carica).

![Il player nel lettore](../../images/plugin-audiobook-player.png)

<a id="a-part-without-audio"></a>

### Una parte senza audio

Il player si ferma su una parte che non ha audio, in modo che una parte della storia non venga saltata, e lo segnala. Quando l'estensione [Read Aloud](tts-reader.md) è installata, la barra mostra anche un pulsante con l'altoparlante, **Read this part (and the next ones without audio) with the voice of the browser**. Nulla viene letto con una voce artificiale a meno che tu non lo prema. Legge allora quella parte e le parti seguenti che non hanno audio con la voce del tuo dispositivo, e quando raggiunge una parte che ha audio il player riprende il comando. Le parti successive senza audio nello stesso ascolto vengono lette allo stesso modo senza chiedere di nuovo; **Interrompi / Ferma** lo zittisce, e riavviare il player chiede di nuovo. La voce, la velocità e il tono sono quelli di Read Aloud.
<a id="commands"></a>

## Comandi

Le stesse operazioni come [comandi](../commands/index.md) (la riga di comando dell'editor della storia, la macro `command` di un template, un agente). Le parti sono numerate come le numera la finestra Convert, oppure indicate con il loro handle.

| Comando | Cosa fa |
|---|---|
| `/audiobook-status [from [to]]` | Il server vocale in uso, il modo in cui il libro converte da solo, quante parti hanno l'audio (nessuna, pronto, più vecchio del testo, più vecchio del copione), lo stato di ciascuna parte elencata nello studio e la coda. Lento solo quando il libro è lungo. |
| `/audiobook-convert [from [to [labelling [what [wait]]]]]` | Mette le parti in coda (tutto il libro senza argomenti, una sola parte quando è indicato solo `from`). `labelling` `true` usa il modello del libro; `what` è `audio` oppure `script` (solo il copione per lo studio, nulla viene letto ad alta voce). Con `wait` `true` il comando resta attivo finché i lavori non sono finiti, mostra a che punto sono e indica come si è concluso ciascuno; se lo si interrompe, annulla i lavori non ancora iniziati. |
| `/audiobook-stop` | Annulla le parti in attesa; quella in corso si ferma dopo il suo frammento. |
| `/audiobook-set-part-status part status` | `draft`, `reviewed` o `final` nello studio; la parte ha bisogno di un copione. |
| `/audiobook-cast` | Il narratore, il ripiego, i personaggi del cast con i loro attori, gli attori di base dei parlanti senza nome e i parlanti senza nome incontrati finora (genere, età, variazione). |

![Il risultato di un comando](../../images/plugin-audiobook-command.png)

L'audio viene creato per **il tuo** libro, non per la copia di lavoro nascosta di un [agente](../agents.md): un agente può leggere il cast, mentre gli altri comandi gli rispondono con un rifiuto, dicendo che devi eseguirli tu. Eseguili dalla riga di comando, oppure affida a un agente il compito di preparare il libro (annotare, rivedere) e converti tu stesso.

<a id="notifications"></a>

## Notifiche

Quando un gruppo di conversioni è terminato, il browser può avvisarti ([notifiche](../account.md#notifications)), così puoi lasciare la scheda mentre il server vocale lavora. Nell'elenco delle notifiche della pagina *Impostazioni* ci sono due voci: **Convert to audio** (i gruppi che avvii nella finestra o con il comando) e **Convert to audio (automatic)** (una nuova parte trasformata in audio automaticamente). Un gruppo che hai interrotto non invia notifiche, mentre un gruppo con una parte fallita segnala il fallimento.

![L'elenco delle notifiche](../../images/plugin-audiobook-notifications.png)

<a id="what-it-does-not-do-yet"></a>

## Cosa non fa (ancora)

- Solo mp3 e wav (niente opus); il volume dei singoli frammenti è quello che danno le voci.
- Nessun effetto sonoro né suono ambientale.
- Tre motori vocali: Chatterbox, e Higgs Audio v3 e DramaBox in ComfyUI.
- L'ascolto di prova di una voce al di fuori di un segmento.
- Il cast non fa parte del backup di un libro per quanto riguarda i tuoi *attori*: un libro ripristinato conserva il suo cast, ma indica attori che devono esistere nel tuo account.
