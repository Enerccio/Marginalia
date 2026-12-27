---
label: Storyboard
order: 32
---

# Storyboard

Trasforma le scene della tua storia in clip video. Il modello scrive una sceneggiatura a partire dalle parti che scegli, poi la divide in clip di circa
cinque secondi, ciascuna con un prompt per un modello video. Storyboard non crea i video: porti i prompt al programma che li produce
(ComfyUI, un servizio online) e riporti qui i video finiti per vedere la scena in ordine.

Scegli **Storyboard** nel menu delle impostazioni (⚙) dell'[editor della storia](../books/story-editor.md). Lo storyboard è conservato insieme al libro, quindi
si trova nei [backup](../books/backups.md) e nelle copie del libro.

In alto scegli il modello linguistico e il protocollo che scrivono i testi, e il **Modello video** che creerà i video: i prompt
sono scritti nello stile che quel modello comprende. *General* va bene per la maggior parte dei modelli; *LTX-2* e *Wan 2.2* hanno uno stile proprio e un proprio numero di fotogrammi.

<a id="scenes-and-the-script"></a>

## Scene e sceneggiatura

1. **Nuova scena** aggiunge una scena. Dalle un titolo e indica la prima e l'ultima parte della storia che mostra.
2. **Contesto prima** e **Contesto dopo** sono altre parti che il modello legge come sfondo ma non mostra.
3. Se vuoi, descrivi la scena: cosa mostrare, l'atmosfera, il ritmo, cosa lasciare fuori. La descrizione può scegliere solo un passaggio delle
   parti.
4. **Scrivi la sceneggiatura** genera in streaming la sceneggiatura: l'ambientazione, chi è presente e i momenti numerati con l'azione e il dialogo. Modificala
   come preferisci: tutto ciò che viene dopo nasce da lei.

Anche il lore del libro attivato dalla scena viene dato al modello. Il pulsante con l'occhio mostra la richiesta completa.

Se in seguito modifichi una parte della storia, la scena ti indica quali parti sono cambiate da quando è stata scritta la sceneggiatura. Nulla viene riscritto da
solo: scrivi di nuovo la sceneggiatura, oppure fai clic su **Va ancora bene**.

<a id="cast-and-look"></a>

## Personaggi e aspetto

Un modello video non conosce i tuoi personaggi, e ogni clip viene creata per conto suo. **Personaggi e aspetto** conserva l'aspetto di ogni personaggio e luogo, per
tutto il libro. **Bozza dalla scena** permette al modello di descrivere quelli della sceneggiatura che non ci sono ancora; puoi modificarli e aggiungerne di tuoi.

Un prompt li nomina tra parentesi quadre, per esempio `[Mizuki] opens the door`. Al modello video arriva l'**Aspetto** al posto del nome, e l'**Etichetta breve**
quando il nome ricompare nello stesso prompt. Così una modifica all'aspetto raggiunge tutti i prompt in una volta. Una **Immagine di riferimento** serve ai
modelli video che ne accettano una; si trova nello ZIP dell'esportazione.

<a id="clips"></a>

## Clip

**Crea le clip** divide la sceneggiatura in clip. Compaiono una alla volta mentre il modello scrive. Selezionane una per modificarla: la durata, l'inquadratura, la camera,
l'azione, la luce, i personaggi, il luogo, il dialogo e il sonoro, come finisce e il prompt. Sotto il prompt c'è ciò che riceve il modello video.

| Azione | Cosa fa |
|---|---|
| **Riscrivi** | Il modello riscrive la clip seguendo la tua istruzione ("più vicino", "lei non sorride"). |
| **Dividi** | Ricava due clip da una. |
| **Unisci alla successiva** | Ricava una clip da due. I video di entrambe restano. |
| **Inserisci dopo** | Scrive una nuova clip tra questa e la successiva. |
| **Riscrivi il prompt** | Riscrive il prompt a partire dai campi, che restano come sono. |
| **Annulla modifica** | Annulla l'ultima modifica del modello o l'ultima eliminazione. Un secondo clic la ripristina. |

Trascina le clip, o usa le frecce, per cambiarne l'ordine. Una clip **Bloccata** non viene modificata dal modello e resta al suo posto quando crei di nuovo
le clip.

L'elenco segnala ciò che non è più coerente: la sceneggiatura è cambiata dopo la creazione della clip, un campo è cambiato dopo la scrittura del prompt, una
clip prosegue un'altra che non la precede più, il dialogo è troppo lungo per la clip, oppure il video è stato creato da un altro prompt.

<a id="clips-that-continue-each-other"></a>

### Clip che si susseguono

Una clip può proseguire dall'ultimo fotogramma della clip precedente. Quando quella clip ha un video, **Ultimo fotogramma della clip precedente** trasforma
il fotogramma nell'**Immagine iniziale** di questa, per un modello video che parte da un'immagine. Puoi anche caricare un'immagine iniziale.

<a id="taking-the-prompts-out"></a>

## Portare fuori i prompt

**Copia il prompt** copia il prompt di una clip. **Esporta** li contiene tutti, per la scena aperta o per tutte le scene: negli appunti, come
elenco di inquadrature da leggere (Markdown), come JSON per i tuoi script e flussi di lavoro, oppure come ZIP con entrambi e le immagini.

Ogni clip ha un breve **codice**, come `k7f3`. Mantienilo nel nome del file video: così il video trova la sua clip. L'esportazione propone un
nome di file con il codice.

<a id="bringing-the-videos-back"></a>

## Riportare i video

Trascina i video nella scheda **Clip**, oppure fai clic su **Aggiungi video** (MP4, MOV, WebM o MKV). Un video con il codice di una clip nel nome va a quella
clip; per gli altri scegli tu la clip. Una clip può avere più video: scegli quello da usare ed elimina gli altri quando
non ti servono.

Storyboard conserva una piccola anteprima di ogni video. **Riproduci la scena** riproduce le clip in ordine; una clip senza video mostra il suo testo per
tutta la sua durata. Un clic passa alla clip successiva.

Se il tuo amministratore ha stabilito un luogo per i video completi, viene conservato anche l'originale e **Riproduci l'originale** lo mostra. Con una cartella collegata,
**Cerca nuovi video** include i video comparsi lì con il codice di una clip nel nome.

<a id="settings"></a>

## Impostazioni

*Settings → Extension Settings → Storyboard Settings* contiene:

- un testo da anteporre a ogni richiesta,
- la lingua dei prompt: inglese per impostazione predefinita, perché è la lingua che la maggior parte dei modelli video comprende meglio. Il dialogo resta nella lingua della storia,
- i prompt della sceneggiatura, dei personaggi, delle clip e delle modifiche di una clip,
- per ogni modello video, la frequenza dei fotogrammi, il numero di fotogrammi che può creare, le dimensioni, se produce il sonoro e come vuole il prompt.

<a id="for-administrators"></a>

### Per gli amministratori

La stessa pagina contiene l'archiviazione dei video, per tutti gli utenti dell'installazione. Aggiungi prima le
[posizioni di archiviazione](../administration/storage-locations.md), insieme agli utenti che possono usarle.

| Impostazione | |
|---|---|
| **Conserva i video caricati in** | Una posizione gestita per i video completi. Senza di essa viene conservata solo l'anteprima. |
| **Cerca i nuovi video in** | Una posizione collegata, per esempio la cartella di output di ComfyUI, e facoltativamente una cartella al suo interno. |

Le anteprime richiedono il programma **ffmpeg** sul server, in `PATH` oppure indicato dalla variabile d'ambiente `MARGINALIA_FFMPEG`. Senza di esso non ci sono piccole anteprime né
ultimi fotogrammi; un video viene allora conservato così com'è se è impostata una posizione di archiviazione, o se non supera i 10 MB.
