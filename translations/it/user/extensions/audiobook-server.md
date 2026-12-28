---
label: Configurare il server vocale
order: 28
---

# Configurare il server vocale per l'Audiobook

L'estensione [Audiobook](audiobook.md) ha bisogno di un **Chatterbox-TTS-Server** ([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, licenza MIT) raggiungibile via HTTP. Questa pagina riguarda il lato server. Quanto descritto qui è stato provato su una sola macchina (una AMD Radeon AI PRO R9700
da 32 GB, con LiteLLM davanti a tutto, `llama-server` in modalità router); il tuo hardware e il tuo proxy potrebbero richiedere valori diversi.

<a id="which-setup-is-yours"></a>

## Qual è la tua configurazione?

| La tua situazione | Cosa fare |
|---|---|
| Il server vocale gira su **un'altra macchina**, sulla CPU, oppure su una scheda con spazio a sufficienza **accanto al modello linguistico** | Avvia il server, inserisci il suo indirizzo in un backend e **non scegliere nessun blocco GPU**. Non serve altro. |
| Il server vocale e il modello linguistico **condividono una sola scheda** e non ci stanno insieme | Ti serve un [blocco GPU](../administration/gpus.md): i suoi passaggi di **acquisizione** liberano la scheda e avviano il server vocale, quelli di **rilascio** lo fermano. È il tema del resto di questa pagina. |
| Il modello linguistico è un modello in cloud | Non c'è nulla da liberare: avvia il server vocale dove preferisci e non scegliere nessun blocco GPU. |

Quindi: **sì, le richieste pre e post servono solo quando i due modelli si alternano su una sola GPU.** Sono ciò che crea l'alternanza: il plugin le invia
una volta sola attorno a un *batch* (tutto ciò che hai avviato con un clic), non attorno a ogni singola parte.

<a id="1-the-speech-server"></a>

## 1. Il server vocale

Esegui Chatterbox-TTS-Server in un container (o dai sorgenti) in modo che `GET /api/model-info` risponda. Cose che contano:

- **Il modello.** Turbo (`chatterbox-turbo`) è il modello predefinito dell'estensione e quello che ha dato i risultati migliori nei test; il modello multilingue serve solo per testi in una lingua diversa da quella del libro. Il modello si imposta nel `config.yaml` del server
  (oppure con `POST /save_settings` e `POST /restart_server`). Il *Modello vocale* del backend deve essere il modello che il server ha caricato dopo i passaggi di acquisizione del suo blocco GPU.
- **Il giapponese richiede `pykakasi` nell'immagine.** Senza di esso il server scrive nel log *pykakasi not available - Japanese text processing skipped* e legge male i kanji. Aggiungi `RUN python3 -m pip install --no-cache-dir pykakasi` al suo Dockerfile (prima di `COPY . .`). Lo stesso salto silenzioso esiste per i pacchetti di ebraico, russo e cinese.
- **Le voci** sono file nella cartella `reference_audio/` del server (montala, così sopravvivono). L'estensione carica da sé le clip dei tuoi attori (`POST /upload_reference`) prima di un batch, con un nome ricavato dall'hash della clip. Il server non ha una chiamata per eliminarle: le clip si accumulano lì.
- Il server **non ha autenticazione**. Non pubblicare la sua porta; se non è su una rete privata, mettigli davanti un proxy.
- `restart: "no"` per un container che viene avviato su richiesta da qualcos'altro. `restart: unless-stopped` lo avvia all'avvio del sistema e occupa la scheda inutilmente.

Nel backend (*Settings → Extension Settings → Audiobook Settings*) inserisci il suo indirizzo, spunta *Il server è su questa macchina o nella mia rete* se è così, premi **Prova la connessione**: *the server answers, the model is loaded* è il risultato che vuoi ottenere.
L'estensione comunica con `/tts` (l'insieme completo dei parametri: voce, lingua, exaggeration, CFG weight, temperature, speed, seed) e con `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`. Se tra te e il server c'è un proxy, deve lasciar passare tutto questo.

## Higgs Audio v3 in ComfyUI

Un backend con il modello vocale **Higgs Audio v3 in ComfyUI** parla con un [ComfyUI](https://github.com/comfyanonymous/ComfyUI) dotato dei nodi della
[TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite), non con Chatterbox-TTS-Server. Il suo indirizzo è quello di ComfyUI (per esempio
`http://gpu-server:8188`). È stato configurato sulla stessa AMD R9700 nell'immagine `yanwk/comfyui-boot:rocm`.

1. **Installa la suite** nella cartella `custom_nodes` di ComfyUI (`git clone https://github.com/diodiogod/TTS-Audio-Suite`). I suoi pacchetti Python vanno nel
   container. Per conservarli quando il container viene ricreato, indica a pip una cartella su un volume: aggiungi `PIP_USER=true` all'ambiente del container e monta
   `./storage/local:/root/.local`.
2. **Non lasciare mai che pip sostituisca il torch dell'immagine** (una build CUDA sostituirebbe quella ROCm). Scrivi le versioni installate in un file e installa usandolo come
   vincolo:
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   Non eseguire il `install.py` della suite nel suo insieme: potrebbe reinstallare torch. `librosa` non è nel suo `requirements.txt` e la suite non si carica senza di esso.
3. **Il modello**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b` (circa 8 GB), oppure lascia che la
   suite lo scarichi la prima volta. Richiede circa 8 GB della scheda grafica.
4. **Prova la connessione** nel backend dice *the server answers* con il modello del nodo quando ComfyUI e il nodo sono presenti.

Cosa fa l'estensione con questo sistema: carica le clip del cast nella cartella di input di ComfyUI (`POST /upload/image`, con un nome ricavato dalla clip), elenca
le voci della suite e le clip con `GET /object_info`, invia a `/prompt` un workflow proprio per ogni pezzo, attende su `/history` e recupera l'audio
da `/view` (il workflow passa anche le informazioni di generazione del nodo TTS al nodo core `PreviewAny`: la suite risponde a un errore con un secondo di silenzio e un'esecuzione riuscita, e solo quelle informazioni dicono che il pezzo è fallito; in tal caso il pezzo fallisce indicando il motivo invece di essere conservato): con ffmpeg sul lato Marginalia come flac, che taglia dopo l'ultima parola, sfuma in uscita e salva come mp3 o wav; senza ffmpeg come mp3 di ComfyUI, senza taglio (il salvataggio in wav allora non funziona). **Dopo ogni pezzo chiama `POST /free` con
`{"free_memory": true}`**: sulla R9700 il terzo pezzo di fila sul modello caricato mandava in crash la scheda grafica (`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI si chiude);
svuotare la memoria tra un pezzo e l'altro mantiene il modello caricato ed evita il problema, al costo di circa 3 secondi a pezzo. ComfyUI viene avviato e fermato attorno a un batch con lo
stesso tipo di richieste usate per il server vocale ([i passaggi](#the-steps)).

**Usa fp32 su una scheda AMD.** Con la precisione `auto` (bf16 sulla R9700 con ROCm 7.2) molti pezzi venivano fuori come farfugliamenti, come effetti sonori (una frase su
dei colpi è diventata undici tonfi) o con una voce sbagliata, e cambiare il seed cambiava solo la fortuna. Gli stessi pezzi in fp32 erano perfetti, parola per parola. La
**Precisione** del backend è fp32 per impostazione predefinita; richiede circa 16 GB della scheda. Il riconoscimento vocale Granite della suite ha lo stesso problema in bf16 (farfugliamenti a partire dal
secondo riconoscimento), quindi l'estensione lo esegue anch'esso in float32.

**La pulizia delle clip** ([Pulizia delle clip](audiobook.md#cleanup-of-clips)) usa altri due nodi della stessa suite, `VocalRemovalNode` (modelli di separazione) e `VoiceFixerNode`, con `LoadAudio` e `SaveAudio` di ComfyUI; non serve nessun altro pacchetto di nodi. La suite scarica un modello la prima volta che viene
usato (i modelli MelBand Roformer pesano circa 900 MB ciascuno). Sulla R9700 i modelli MelBand (voce, denoise) e il voice fixer hanno funzionato, circa 25 secondi
per una clip di 16 secondi. I modelli UVR inizialmente no:

- `UVR-DeEcho-DeReverb` (usato da *Remove echo* e *Film or game clip*) falliva con `module 'samplerate' has no attribute 'resample'`. Il container
  aveva `samplerate` 0.1.0, un wrapper che richiede la libreria di sistema `libsamplerate`, assente nell'immagine. Il pacchetto attuale ne include una propria; installalo
  con il vincolo su torch e riavvia ComfyUI:
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  Dopo questo, la rimozione del riverbero richiedeva circa 5 secondi per una clip di 16 secondi.
- `UVR-DeNoise` non si scaricava (l'indirizzo della suite rispondeva 404); metti il file in `models/TTS/UVR/` a mano per usarlo. Il modello di denoise MelBand
  non richiede nessun passaggio simile ed è quello delle pulizie predefinite.

Il motore **Fish Audio S2 Pro** della suite non funzionava su quella scheda: il suo audio usciva come numeri non validi (NaN). I pesi di Higgs Audio v3 sono rilasciati con una licenza
per la ricerca e non commerciale.
## DramaBox in ComfyUI

Un backend con il modello vocale **DramaBox in ComfyUI** usa lo stesso ComfyUI e lo stesso [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) di Higgs
(passaggi 1 e 2 sopra). Cosa cambia:

- **Il modello** viene scaricato dalla suite la prima volta che lo si usa (circa 16 GB) e richiede circa 24 GB della scheda grafica, quindi non entra accanto a
  Higgs su una scheda da 32 GB. Serve una scheda con CUDA o ROCm.
- **Prova la connessione** risponde *il server risponde* con il modello quando ComfyUI ha il nodo `DramaBoxEngineNode`.
- L'estensione invia un proprio prompt con le impostazioni predefinite del nodo (`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto) e libera la memoria
  dopo ogni generazione, come per Higgs.
- **Higgs e DramaBox su un solo ComfyUI**: quando il motore cambia, l'estensione fa scaricare prima i modelli a ComfyUI. Dai a ogni backend un
  [blocco GPU](../administration/gpus.md) proprio, il cui rilascio arresti ComfyUI, come descritto [più sotto](#one-gpu-for-the-model-and-the-speech): ComfyUI può tenere
  un modello scaricato nella memoria del server.
- Il modello è sotto la **LTX-2 Community License**, vedi [DramaBox](audiobook.md#dramabox-acted-emotions).

<a id="one-gpu-for-the-model-and-the-speech"></a>

## Una sola GPU per il modello e la voce

Una scheda che ospita il modello linguistico non ha spazio per il modello vocale. L'amministratore imposta lo scambio una volta sola in
[Admin → GPUs](../administration/gpus.md), con una GPU e un blocco per ogni cosa che può esservi caricata, e sceglie il blocco nell'AI del
modello linguistico e nel backend vocale. Lo schema è lo stesso per qualsiasi proxy:

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

Un batch (o un campione) del backend vocale esegue i passaggi di acquisizione del blocco vocale quando la GPU contiene il modello linguistico, poi tutti i
pezzi; dopo, la GPU resta occupata dal server vocale. La richiesta successiva al modello linguistico attende il batch, esegue il passaggio di
rilascio del blocco vocale (arresta il server) e prosegue. Più batch e campioni di fila pagano lo scambio una volta sola.

**L'ordine non è negoziabile.** Avviare il container vocale mentre il modello linguistico occupava la scheda ha riempito la memoria dell'host nel test
(30 GB di RAM, lo swap, poi l'OOM killer ha terminato altri servizi): lo scaricamento **deve venire per primo**. Il primo passaggio di acquisizione che fallisce chiude
l'elenco, così nulla parte su una scheda piena; e quando un passaggio di rilascio fallisce, il blocco successivo non viene caricato affatto (la GPU potrebbe essere ancora piena) e il
lavoro termina con l'errore. I passaggi di rilascio vengono eseguiti tutti, qualunque cosa accada a uno di essi.

**Higgs, DramaBox, il riconoscimento vocale e la pulizia delle clip su un solo ComfyUI** hanno ciascuno un proprio blocco, tutti con gli stessi passaggi (scaricare il
modello linguistico, avviare ComfyUI; rilascio: arrestare ComfyUI). ComfyUI conserva nella memoria del server un modello che ha scaricato (Higgs fp32 pesa circa 16 GB), e caricare
il riconoscimento vocale accanto a esso ha mandato il server in esaurimento di memoria nel test; con un blocco per ciascuno ogni cambio riavvia ComfyUI, così ne è caricato sempre uno solo.

Perché *arrestare* il container invece di scaricare il modello dentro il server: uno scaricamento dentro il server ha lasciato occupato circa 1 GB della scheda dopo
molti cambi di modello; arrestare il container libera tutto.

<a id="the-steps"></a>

### I passaggi

Ogni passaggio è un metodo, un indirizzo, degli header, un corpo, un timeout e un'attesa successiva (in secondi); gli header sono memorizzati cifrati, quindi la chiave del
proxy può essere scritta al loro interno (`Authorization: Bearer ...`). Con un LiteLLM davanti a tutto, i passaggi del blocco vocale sono (*Before 1*
fino a *3* sono i suoi passaggi di acquisizione, *After 1* il suo passaggio di rilascio):

| | Metodo e indirizzo | Header | Corpo | Cosa fa |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | Scarica il modello linguistico; risponde l'hook stesso, richiede da 1 a 2 s. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | Avvia il container vocale e risponde quando il server è pronto (circa 13 s). |
| Before 3 (solo se il server parte senza un modello) | `POST http://litellm:4000/gpu/tts/load` | | | Carica il modello (da 8 a 14 s, 50 s la prima volta che viene scaricato). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | Arresta il container (meno di un secondo). |

Per un backend **Higgs** *Before 2* è `POST http://litellm:4000/gpu/comfy/start` (risponde quando ComfyUI è attivo, circa 15 s; il modello viene caricato con il primo
pezzo), non c'è *Before 3*, e *After 1* è `POST http://litellm:4000/gpu/comfy/stop`. I due pass-through sono nel README di `tools/gpu-control`.

Il modello linguistico torna da solo: la successiva richiesta ordinaria fa sì che il router lo carichi (circa un minuto per un modello grande; con l'
[hook della cache dei prompt](../prompt-cache.md) la cache della tua sessione viene ripristinata), quindi dopo il batch non serve alcuna richiesta per ricaricarlo.

Senza LiteLLM le stesse richieste vanno a ciò che avvia e arresta i tuoi container; l'unica regola è l'ordine descritto sopra.

<a id="what-answers-those-addresses"></a>

### Cosa risponde a quegli indirizzi

- **`X-Llama-Unload`** è servito dall'hook `gpu_unload.py` di LiteLLM, descritto con il suo codice in
  [Liberare la GPU per un altro modello](../prompt-cache.md#freeing-the-gpu-for-another-model) (funziona anche senza l'hook della cache). Con una route `openai/*` il nome del modello nel corpo deve iniziare con `openai/`: un altro nome riceve la risposta 400 *dopo* che i modelli sono stati scaricati.
- **`/gpu/tts/start`, `/stop`, `/load`** sono **pass-through endpoint** di LiteLLM verso il piccolo controller `tools/gpu-control` del repository, che avvia e arresta i container per nome. Il suo
  README contiene il file compose con il **Docker socket proxy** (così il controller può avviare e arrestare i container e nient'altro; il socket stesso equivale a root sull'host) e le impostazioni facili da sbagliare: `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**. In LiteLLM:

  ```yaml
  general_settings:
    pass_through_endpoints:
      - path: "/gpu/tts/start"
        target: "http://gpu-control:8000/chatterbox/start"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/stop"
        target: "http://gpu-control:8000/chatterbox/stop"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/load"
        target: "http://chatterbox:8004/restart_server"
  ```

  (il container si chiama `chatterbox` e `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` dice al controller cosa aspettare; il token del controller resta nel suo `.env` e nell'ambiente di LiteLLM, Marginalia ha sempre e solo la chiave di LiteLLM).
- **Tutti i container e LiteLLM condividono una rete Docker** (`docker network create ai`, una sola volta). Metti `networks: [default, ai]` e la rete esterna `ai` in ogni file compose: un `docker network connect` fatto a mano si perde quando un container viene ricreato.

<a id="checking-it"></a>

## Verifica

1. `curl http://<speech server>/api/model-info` risponde (`loaded` true dopo un avvio).
2. *Prova la connessione* nel backend dice che il modello è caricato. Se il blocco GPU è l'unica cosa che avvia il server, provalo con il blocco scelto: *il server risponde, nessun modello è caricato* è la risposta di un server arrestato e riavviato che deve ancora caricare il modello.
3. Converti una breve parte con **Converti in audio**. La finestra mostra i pezzi che vengono prodotti; dopo, il container vocale dovrebbe essere arrestato e `nvidia-smi` / `nvtop` / `rocm-smi` mostrano di nuovo la scheda libera.
4. Se la prima chiamata dopo il caricamento di un modello richiede molto tempo, è il motore che si scalda (una sola volta, 28 s nella prima esecuzione, non più visto in seguito).
<a id="troubleshooting"></a>

## Risoluzione dei problemi

| Sintomo | Causa |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | Il server è partito vuoto (uno script di avvio che scarica il modello una volta): aggiungi il passaggio **Before 3** ai passaggi di acquisizione del lock. |
| I primi pezzi vengono creati, poi il server dice *Model not loaded* e il suo log mostra `Request received for /api/unload` | Qualcosa di diverso da Marginalia scarica il modello (l'estensione non chiama mai `/api/unload`): di solito è uno script di avvio nel container che attende la risposta del server e poi scarica il modello «per tenere leggero l'avvio». La sua attesa può terminare solo dopo il primo pezzo, perché il server a thread singolo era occupato, e lo scaricamento arriva quindi nel mezzo del lotto (un traceback di timeout `urllib` nel log del container indica che lo script sta aspettando). Lo schema da cercare nel file compose è `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`. Sostituiscilo con `command: ["python3", "server.py"]`: un semplice avvio dà già un Turbo caricato, e lo scaricamento serviva solo a tenere libera la scheda dopo un avvio, cosa che a un container avviato e fermato dal controller non serve. Per capire chi l'ha inviato, leggi il log dell'estensione (*Admin → Extensions → Log*): elenca ogni richiesta prima e dopo un lotto con il suo indirizzo e l'ora in cui ha ricevuto risposta, e quando i pezzi iniziano e finiscono; i passaggi del lock della GPU sono nel log dell'applicazione. Uno scaricamento che arriva mentre il log dice che il lotto è in corso, o da un indirizzo che non è nell'elenco, non è dell'estensione. |
| Il lotto si interrompe a metà (il log dell'estensione dice *Cannot reach*, oppure il log del server semplicemente finisce) e un riavvio manuale funziona | Il server è morto, di solito terminato dal sistema perché occupava tutta la memoria (`dmesg \| grep -i oom` sull'host: un processo `python3` di molti GB). L'estensione allora lo riavvia da sola (le richieste dopo il lotto, i passaggi di rilascio e acquisizione del lock della GPU, poi le richieste prima del lotto) e rifà il pezzo una volta; quando il server non può essere riportato in vita, o è di nuovo morto subito, il resto del lotto fallisce subito e il log ne spiega il motivo. Per evitare che un server con una perdita di memoria arrivi a quel punto, imposta **Riavvia il server dopo (pezzi)** nel backend (per esempio 100) e un `mem_limit` sul container, in modo che il sistema termini solo quello. |
| Higgs su ComfyUI: dopo circa 15 pezzi ogni pezzo fallisce con *Higgs failed on the server: CUDA out of memory* (`Tried to allocate 1.45 GiB`), finché ComfyUI non viene riavviato | Il codec audio di Higgs non viene mai liberato: transformers 5.15.1 conserva in una cache ogni codec caricato (`@lru_cache` su un metodo di `HiggsAudioV2TokenizerModel`), circa 770 MB della scheda in fp32 per ogni ricaricamento del modello, e la suite lo ricarica a ogni pezzo una volta che ComfyUI lo ha scaricato. Imposta **Riavvia il server dopo (pezzi)** nel backend a 10, oppure svuota quella cache quando la suite abbandona il modello (`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`) finché transformers non risolve il problema. |
| La conversione fallisce subito con la risposta del proxy | Il primo passaggio di acquisizione del lock della GPU è fallito (una chiave errata, la route di scaricamento non trovata); l'elenco si ferma lì di proposito. |
| La memoria dell'host si esaurisce all'avvio del lotto | Il modello linguistico era ancora sulla scheda: il passaggio di scaricamento manca dal lock della voce o non è il primo, oppure l'AI del modello linguistico non ha un lock della stessa GPU. |
| Il giapponese viene letto come un insieme di suoni senza senso | `pykakasi` manca nell'immagine del server; per quel pezzo anche il backend deve essere quello multilingue. |
| Il caricamento di una clip fallisce dietro un proxy | Il proxy deve far passare invariato un corpo multipart (`/upload_reference`). Non è stato provato con il pass-through di LiteLLM; usa un file di voce del server (`predefined:Name.wav`) finché non funziona. |
| Il lotto di un altro utente scarica il modello sotto il tuo | Ogni backend e ogni AI su una stessa scheda devono indicare un lock della stessa [GPU](../administration/gpus.md): solo così si alternano. Un backend senza lock non aspetta nessuno. Due installazioni di Marginalia sulla stessa scheda non condividono una GPU. |
