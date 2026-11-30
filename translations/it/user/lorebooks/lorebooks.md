---
label: Creare lorebook
order: 100
---

# Creare lorebook

<a id="the-lorebook-editor"></a>

## L'editor dei lorebook

Apri la scheda **Lorebooks**. L'editor mostra un lorebook alla volta; sceglilo nel campo **Lorebook** in alto.
I lorebook appartengono al tuo account: gli altri utenti non li vedono, a meno che tu non ne [condivida](#sharing-a-lorebook) uno.

La barra degli strumenti ha due righe, che in una finestra stretta vanno a capo su più righe: la prima è per i lorebook (da **Lorebook** a **Tag lorebooks**), la seconda per le voci del lorebook selezionato (da **Add Entry** a **Refresh**).

| Pulsante | |
|---|---|
| **Lorebook** | Seleziona il lorebook da modificare. |
| **Only root lorebooks** | Elenca solo i lorebook che non sono sotto-lorebook di un altro (il lorebook selezionato resta nell'elenco). |
| **Add Lorebook** | Crea un nuovo lorebook chiamato *New Lorebook* e lo seleziona. |
| Clone (icona con due fogli) | Fa una copia del lorebook selezionato: chiede il nome (quello dell'originale con *(Copy)*) e seleziona la copia. La copia ha le stesse voci (con le loro impostazioni, i tag e i tag negativi), i tag, la descrizione e i dati delle estensioni. I suoi sotto-lorebook non vengono copiati: la copia usa gli stessi. L'originale non viene modificato. |
| **Delete Lorebook** | Elimina il lorebook selezionato (dopo conferma). |
| Import (icona di file) | **Import Marginalia Lorebook**, **Import from SillyTavern**, **Import from archive** (uno zip di file `.md`) o **Import from other user** (un lorebook che un altro utente [condivide](#sharing-a-lorebook)), vedi [Importazione ed esportazione](import-export.md). |
| Export (icona di file) | Scarica il lorebook con i suoi sotto-lorebook, vedi [Importazione ed esportazione](import-export.md#exporting). |
| Tags (icona dei tag) | **Tag lorebooks**: mette un tag su molti lorebook in una volta, vedi [più avanti](#tagging-many-at-once). Non è mostrato per un lorebook aperto in un libro. |
| Description (icona con righe, ultima della prima riga) | **Edit description**: apre una finestra in cui scrivere di che cosa parla il lorebook, vedi [più avanti](#description). |
| **Add Entry** | Aggiunge una voce al lorebook, vedi [Voci e attivazione](entries.md). |
| **Full-screen editor** | Apre le voci del lorebook in una finestra a schermo intero con schede, vedi [Modificare a schermo intero](#editing-in-full-screen). Solo su desktop. |
| **Search and replace** | Cambia un testo nel nome, nel testo e nel commento delle voci del lorebook, vedi [Cerca e sostituisci](entries.md#search-and-replace). |
| **Mass edit** | Apre tutte le voci del lorebook e dei suoi sotto-lorebook in un'unica tabella, vedi [Modifica di massa](#mass-edit). |
| Tags (icona dei tag, a destra di **Search and replace**, seconda riga) | **Tag entries**: mette un tag su molte voci del lorebook selezionato in una volta, vedi [più avanti](#tagging-many-at-once). |
| **Preview activation** | Mostra quali voci userebbe un turno con un testo scritto da te, e perché, vedi [Anteprima dell'attivazione](entries.md#preview-activation). |
| **Refresh** | Ricarica le voci. |
| Casella di ricerca | Mostra solo le voci che contengono il testo, vedi [Cercare ed eliminare molte voci](entries.md#searching-and-deleting-many-entries). |
| **Delete selected** | Compare quando nell'elenco ci sono voci selezionate; le elimina dopo conferma. |

Sotto la barra degli strumenti ci sono le impostazioni del lorebook selezionato:

| Campo | |
|---|---|
| **Name** | Il nome del lorebook, mostrato quando lo scegli per un libro o come sotto-lorebook. |
| **Sub Lorebooks** | Altri lorebook le cui voci sono incluse insieme a questo, vedi [più avanti](#sub-lorebooks). Fai clic sul nome di un sotto-lorebook selezionato per aprirlo. |
| **Tags** | I tag dell'intero lorebook; contano come tag di ciascuna delle sue voci, vedi [Tag](entries.md#tags). |
| **Scan depth** | Da `0` a `5`: quante volte il contenuto delle voci usate viene esaminato in cerca dei filtri delle altre voci, vedi [Voci richiamate da altre voci](entries.md#entries-brought-in-by-other-entries). Vale per le voci del lorebook usato da un libro e per quelle dei suoi sotto-lorebook, a meno che un sotto-lorebook non abbia una profondità propria (riga successiva). |
| **Scan depth as a sub lorebook** | Vuoto, oppure da `0` a `5`: la profondità di scansione per le voci di questo lorebook quando è un sotto-lorebook di quello usato da un libro. Vuoto significa la profondità di scansione di quel lorebook; `0` significa che le voci di questo lorebook non vengono mai trovate attraverso il contenuto di altre. |
| **Enabled** | Se non è spuntato, il lorebook non contribuisce con nulla: né le sue voci né quelle dei suoi sotto-lorebook. |
| **Share with other users** | Se è spuntato, gli altri utenti possono guardare il lorebook e importarne una copia, vedi [più avanti](#sharing-a-lorebook). Disattivato per un nuovo lorebook. |

Sotto le impostazioni c'è la [descrizione](#description) del lorebook, quando ne ha una.

Il resto dell'editor è l'elenco delle [voci](entries.md). Tutte le modifiche vengono salvate man mano che le fai.

<a id="description"></a>

### Descrizione

La descrizione è formata da poche parole (o righe) sul lorebook: di che mondo si tratta, a che cosa serve, quale libro lo usa. Fai clic sull'icona con le righe nella prima riga della barra degli strumenti, scrivi la descrizione nella finestra e conferma; un testo vuoto la rimuove. Un lorebook che ha una descrizione la mostra in una sola riga sotto le impostazioni, troncata con i puntini di sospensione dove non ci sta; lascia fermo il puntatore del mouse sulla riga per leggerla tutta. La descrizione viene copiata insieme al lorebook (clonazione, esportazione, importazione, backup) ed è il testo che gli altri utenti vedono accanto al suo nome quando lo condividi.

![La finestra della descrizione di un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Condividere un lorebook

Spunta **Share with other users** e ogni altro utente di questa installazione vedrà il lorebook in **Import from other user** (il pulsante di importazione nella prima riga della barra degli strumenti), con il nome, l'autore (il tuo nome completo, oppure il tuo nome di accesso se non ne hai uno) e la descrizione. Gli altri possono aprire una riga per leggere le voci (e le voci dei sotto-lorebook) e importarne una copia. Togli la spunta e il lorebook sparisce dal loro elenco; le copie che hanno già fatto restano loro.

* La condivisione è in sola lettura. Nessun altro può modificare, eliminare o usare in un libro il tuo lorebook; il tuo lorebook resta tuo e lo vedi come prima.
* Un'importazione crea **nuovi lorebook dell'altro utente**: il lorebook e i suoi sotto-lorebook **condivisi**, a qualsiasi livello di profondità, con le voci, i tag e la descrizione, collegati come lo sono i tuoi. Le copie sono private (non condivise): ciò che fai in seguito con il tuo lorebook non le raggiunge, e ciò che gli altri modificano non raggiunge il tuo.
* **Vengono mostrati e copiati solo i sotto-lorebook che sono a loro volta condivisi.** Un sotto-lorebook non condiviso viene escluso insieme a tutto ciò che sta sotto di esso, anche a un lorebook condiviso più in basso. Quando spunti **Share with other users** su un lorebook che ha sotto-lorebook non condivisi, una domanda chiede se condividere anche quelli: **Yes** condivide il lorebook e tutti i sotto-lorebook (a qualsiasi livello di profondità), **No** condivide solo il lorebook, **Cancel** non condivide nulla e lascia la casella senza spunta. Un sotto-lorebook che aggiungi in seguito non è condiviso finché non lo condividi.
* Togliere la spunta dalla casella interrompe la condivisione solo di quel lorebook; i suoi sotto-lorebook restano condivisi (e compaiono per conto proprio nell'elenco degli altri) finché non togli la spunta anche a loro.
* I lorebook eliminati, le copie di lavoro degli agenti e i tuoi stessi lorebook non sono elencati, e non viene elencato nulla di un utente che è stato eliminato.

Sotto le impostazioni è mostrata la stima dei token delle voci abilitate del lorebook. Il link **Count with subbooks** accanto somma
i token delle voci abilitate del lorebook e di tutti i suoi sotto-lorebook, a qualsiasi livello di profondità, e mostra il totale lì accanto. Come quando
si scrive una storia, un sotto-lorebook disabilitato viene escluso insieme ai lorebook sotto di esso, e un lorebook che è sotto-lorebook in più punti conta una volta sola.
Il totale è un conteggio del momento in cui fai clic: se modifichi una voce sparisce, e puoi fare di nuovo clic per ricontare.

Un lorebook di un libro su cui lavora un agente è mostrato in sola lettura (vedi [Agenti](../agents.md)), senza **Add Entry**, **Search and replace**, **Mass edit**, **Delete Lorebook** e le impostazioni; **Add Lorebook**, l'importazione, l'esportazione e **Refresh** restano, così puoi sempre iniziare un altro lorebook.
## Mass edit

**Mass edit** apre una finestra con tutte le voci del lorebook selezionato **e dei suoi sotto-lorebook** (a qualsiasi profondità) in un'unica tabella,
ordinate in base all'**Order** delle voci (le voci con lo stesso ordine per lorebook, poi per nome). Serve a riordinare un lorebook grande:

- Modifica direttamente la casella *enabled*, l'**Entry Name**, l'**Order**, i **Tags**, il **Filtering Mode**, il **Filtering**, l'**Insertion Mode**, i
  **Negative Tags**, l'**Activation Context** con le sue **Parts**, l'intervallo di parti (**From message** e **To message**, vuoto: nessun limite) e
  la **Note** di una voce, come nell'editor. Ogni voce occupa una riga; la tabella scorre verso il basso (e di lato quando la
  finestra è stretta). Quando cambi l'ordine, la riga si sposta nella sua nuova posizione. Il testo di una voce è abbreviato nella tabella; apri la voce nel
  lorebook per leggerlo o modificarlo per intero.
- La casella **Lorebook** di una riga indica in quale lorebook si trova la voce. Scegline un altro (il lorebook stesso o uno qualsiasi dei suoi sotto-lorebook) per spostarvi la voce.
- Per spostare molte voci, spuntale (la casella nell'intestazione le spunta tutte), scegli **Move to lorebook** in basso e premi **Move checked**.
- Per eliminare molte voci, spuntale e premi **Delete checked**; chiede conferma una sola volta e le sposta nel [cestino](../trash.md).
- Un lorebook su cui sta lavorando un agente è bloccato: le sue voci sono in grigio e non possono essere modificate né spostate, e non vi si può spostare
  nulla. Il controllo viene fatto per ogni lorebook, quindi un lorebook può essere libero mentre uno dei suoi sotto-lorebook è bloccato (perché è usato da un altro libro).
  **Refresh** rilegge la finestra per vedere se un blocco è stato rimosso.

Il lorebook nell'editor viene aggiornato quando la finestra viene chiusa dopo una modifica.

![Modifica in blocco di un lorebook e dei suoi sotto-lorebook](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Modificare a schermo intero

**Full-screen editor** (seconda riga della barra degli strumenti) apre il lorebook selezionato in una finestra che riempie lo schermo, per lavorare
sulle voci lunghe (il pulsante di espansione nella riga di una voce apre la finestra su quella voce); la scheda *Lorebook* della finestra di un libro ha lo stesso pulsante, per il lorebook mostrato lì. La finestra ha come titolo il nome del lorebook. È un insieme di schede come quelle dell'[editor della storia](../books/story-editor.md): trascina una scheda per metterla accanto o
sotto un'altra, e trascina i divisori tra di esse.

![L'editor del lorebook a schermo intero: l'elenco delle voci e due voci aperte in schede](../../images/lorebook-fullscreen.png)

- La scheda **Entries** elenca le voci, con la casella di ricerca e i filtri per tag e stato della pagina del lorebook,
  **Add Entry**, **Mass edit**, **Tag entries**, **Preview activation** e **Refresh** (la modifica di massa e i tag mostrano le loro
  modifiche anche nelle schede aperte). Con **Include sub lorebooks** elenca anche le voci dei
  [sotto-lorebook](#sub-lorebooks), ciascuna con il nome del suo lorebook; **Add Entry** aggiunge allora la voce al lorebook
  scelto accanto al pulsante, e la scheda di una voce di questo tipo indica il suo lorebook. Non si può chiudere. Ogni riga ha tre pulsanti:
  - **Open** (icona della penna, oppure un doppio clic sulla riga) mostra la voce nella scheda di voce che hai usato per ultima o, se non ce n'è nessuna,
    ne apre una in una colonna a destra dell'elenco;
  - **Open in new tab** (icona della freccia) aggiunge una scheda per la voce, accanto alla scheda di voce che hai usato per ultima;
  - **Delete** (icona del cestino) elimina la voce dopo una conferma, e chiude la sua scheda.

  Una voce è aperta al massimo in una scheda: aprendola di nuovo viene mostrata la scheda che ha già.
- Una **scheda di voce** contiene, dall'alto: il **Name**, l'**Order** ed **Enabled**; **Settings**, un pannello che puoi ripiegare,
  con le altre impostazioni della voce (modalità di filtro e filtro, modalità di inserimento, contesto e parti di attivazione,
  tag e tag negativi, l'intervallo di parti, le caselle di controllo della ricorsione e la condizione, vedi
  [Voci e attivazione](entries.md)); poi il **contenuto** in un editor Markdown (ogni scheda ricorda se mostra il testo, il
  testo e l'anteprima, oppure l'anteprima, anche quando la finestra viene riaperta), e la **nota** accanto quando
  **Show note** è selezionato. L'occhio apre l'[anteprima di attivazione](entries.md#preview-activation) per questa voce. La riga in basso mostra i token stimati del contenuto e, in rosso, che cosa non va nel suo
  template (viene salvato comunque). Chiudi una scheda con la sua **×**.
- **Immagini nelle voci.** Incolla un'immagine nel contenuto, trascinane una sopra oppure scegline una con il pulsante delle immagini della barra degli strumenti
  (PNG, JPEG, GIF o WebP, fino a 10 MB). Viene conservata insieme ai tuoi file (la scheda *Resources*) e nel contenuto compare una
  riga come `![Map](resource:…)` nel punto in cui si trovava il cursore; l'anteprima mostra l'immagine, e il testo tra parentesi quadre è la sua didascalia.
  Cancella la riga per togliere l'immagine dalla voce. Il modello legge la voce senza queste righe. Le immagini
  vere e proprie vengono inviate solo quando le impostazioni del modello indicano *Multimodal (accepts images)* (vedi [Provider di inferenza](../inference-providers.md)).
  Le immagini viaggiano con il lorebook: un clone, una copia di un lorebook condiviso, un file di lorebook esportato e il backup di un libro
  con i suoi file le includono, e la copia riceve immagini tutte sue. L'esportazione per SillyTavern e le esportazioni del libro le lasciano
  fuori. La scheda *Lorebook* della storia le mostra sotto il testo della voce. Quando le immagini vengono inviate, una generazione le conta
  nello spazio del prompt (alla storia scritta fin lì resta meno spazio), nel *Token Usage* della parte e nei token della
  voce in *Lore Usage*: Anthropic e Google le contano esattamente, per gli altri modelli Marginalia stima circa un token
  ogni 750 pixel dell'immagine così come viene inviata (un'immagine grande viene prima ridotta a 1568 pixel sul lato più lungo). Le
  stime dell'editor del lorebook, della vista del lorebook e dell'anteprima di attivazione contano le immagini allo stesso modo (come se il
  modello le accettasse) e il testo senza le righe delle immagini.
- **Saltare da una voce all'altra.** Fai Ctrl+clic (Cmd+clic su Mac) sul nome o su una parola chiave di un'altra voce nel contenuto, nel
  testo o nell'anteprima, per aprire quella voce nella scheda che hai usato per ultima; con anche Shift si apre in una nuova scheda. La
  riga in basso elenca inoltre, dopo **Mentioned in:**, le voci il cui contenuto nomina questa; fai clic su una per aprirla,
  Shift+clic per una nuova scheda. Una voce è nominata tramite il suo nome e le parole del suo filtro (ogni parola chiave, l'intero testo di
  un filtro *Text*, ciò che un'espressione regolare trova), come parole intere, senza distinzione tra maiuscole e minuscole. Questo si avvicina a ciò che
  segue la [ricorsione](entries.md), ma non è la stessa cosa: la ricorsione trova una parola chiave anche all'interno di una parola più lunga, richiede tutte le
  parole chiave di un filtro *AND* e controlla i tag e la condizione.
- L'editor Markdown ha una barra degli strumenti (grassetto, corsivo, barrato, una linea, titoli, citazione, codice, blocco di codice, tabella e i
  tre tipi di elenco) e, a destra, le viste *edit*, *edit with preview* (quella predefinita) e *preview*. I tasti
  consueti funzionano (Ctrl+B, Ctrl+I...); Tab passa al campo successivo invece di far rientrare il testo. Quello che scrivi viene salvato quando smetti
  di digitare per un momento e quando esci dall'editor.
- L'intestazione mostra i token stimati delle voci abilitate, **Count with subbooks** e **Search and
  replace**, che mostra il testo sostituito anche nelle schede aperte.

Tutte le modifiche vengono salvate man mano che le fai, quindi con **Close** non si perde nulla. La finestra ricorda come l'hai lasciata, per ogni lorebook:
la volta successiva si apre con le stesse voci nelle stesse schede, disposte allo stesso modo (le voci eliminate nel frattempo vengono escluse). Quando la
finestra viene chiusa, la pagina del lorebook mostra di nuovo le voci.

**Modifiche fatte altrove.** Una modifica in una scheda viene salvata nella voce così com'è memorizzata in quel momento, quindi ciò che è stato cambiato
altrove (la pagina del lorebook, la modifica di massa, un'altra finestra) negli *altri* campi della voce rimane, e la scheda lo mostra.
Se il **contenuto** o la **nota** sono stati modificati altrove da quando la scheda li ha mostrati, il tuo testo non viene salvato sopra: la riga in
basso lo segnala, con **Keep my text** (salva comunque il tuo) e **Load the saved text** (scarta il tuo). Una voce eliminata altrove
chiude la propria scheda.
La finestra segue anche ciò che viene salvato mentre è aperta: quando un agente o un'altra finestra (un'altra scheda del browser, la
scheda del lorebook della storia) salva o elimina una voce, l'elenco viene ricaricato e la scheda di quella voce la mostra com'è
ora (la scheda di una voce eliminata si chiude). Una scheda il cui testo è in attesa di **Keep my text** o **Load the saved text** viene lasciata
così com'è finché non rispondi. Una modifica salvata nello stesso secondo in cui stai scrivendo può ancora incrociarsi con la tua: la riga in basso chiede allora come sopra.

**Agenti.** La finestra non è disponibile mentre un agente lavora su un libro che usa il lorebook. Se un'esecuzione parte mentre la
finestra è aperta, la finestra diventa di sola lettura alla tua modifica successiva o quando cambi scheda: una barra indica l'agente (e segnala
quando non è stato possibile salvare la tua ultima modifica). Metti in pausa o ferma l'esecuzione, poi fai clic su **Check again**: le voci vengono caricate come
le ha lasciate l'esecuzione e puoi di nuovo modificarle.

Anche le estensioni [Lore Generator](../extensions/lore-generator.md) e [Lorebook VCS](../extensions/lorebook-vcs.md) funzionano
qui: la bacchetta si trova nelle righe dell'elenco e nella riga del nome di una scheda di voce, il pannello delle revisioni è sopra l'elenco e
la barra delle revisioni di una voce è nella sua scheda.

<a id="tagging-many-at-once"></a>

## Assegnare tag a molti elementi insieme

I due pulsanti dei tag nella barra degli strumenti aprono la stessa finestra, che assegna un tag a molti elementi o lo toglie da essi: **Tag lorebooks** elenca
i tuoi lorebook, **Tag entries** le voci del lorebook selezionato. Scegli il **Tag** (oppure scrivine uno nuovo e premi Enter);
l'elenco mostra ogni elemento con i suoi tag, e gli elementi che hanno il tag scelto vengono per primi, con il tag evidenziato. I pulsanti
**+** e **-** di una riga applicano o rimuovono il tag per quell'elemento; spunta diversi elementi (la casella nell'intestazione li spunta tutti) e
usa **Apply the tag to the checked** o **Remove the tag from the checked** in basso per farlo su tutti. Un elemento
su cui lavora un agente (un lorebook di un libro con un agente in esecuzione, e quindi tutte le sue voci) è disattivato in grigio e non può essere modificato
finché l'esecuzione non viene messa in pausa o fermata. La finestra assegna tag anche ai [libri](../books/managing-books.md#tagging-many-books-at-once).
I tag che mette sulle voci sono quelli ordinari, vedi [Tag](entries.md#tags); i tag negativi si impostano nella voce stessa.

![Assegnare tag alle voci di un lorebook](../../images/multi-tag-entries.png)
<a id="using-a-lorebook-in-a-book"></a>

## Usare un lorebook in un libro

Apri il libro e la sua scheda **Lorebook**, poi scegli il lorebook nel campo **Lorebook**. L'editor sottostante mostra il
lorebook, così puoi aggiungere e modificare le voci mentre scrivi. Svuota il campo per scrivere senza lorebook.

Un libro usa un solo lorebook. Per usarne diversi, crea un lorebook che li includa come sotto-lorebook e usa quello.

Lo stesso lorebook può essere usato da un numero qualsiasi di libri. Le modifiche apportate valgono per tutti a partire dalla successiva parte
generata; le parti già scritte conservano le informazioni del lorebook con cui sono state scritte.

<a id="sub-lorebooks"></a>

## Sotto-lorebook

**Sub Lorebooks** include in questo lorebook le voci di altri lorebook. Una configurazione tipica:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- I sotto-lorebook possono avere a loro volta dei sotto-lorebook; tutti i livelli sono inclusi.
- Un lorebook può essere sotto-lorebook di diversi lorebook. Quando viene raggiunto più di una volta, le sue voci vengono comunque usate
  una sola volta.
- Un lorebook non può includere se stesso, né direttamente né attraverso altri lorebook: una scelta del genere viene rifiutata con il messaggio
  *Cannot select sub lorebook: cycle detected.*
- Un sotto-lorebook disattivato viene escluso insieme a tutto ciò che include.

![Un lorebook con due sotto-lorebook: i token con e senza di essi](../../images/lorebook-sub-lorebooks.png)

Le voci di tutti i lorebook inclusi vengono riunite e ordinate in base al loro [ordine](entries.md#order-and-insertion),
indipendentemente dal lorebook da cui provengono.

<a id="disabling-and-deleting"></a>

## Disattivare ed eliminare

Togli la spunta da **Enabled** per disattivare un lorebook per un po', per esempio per vedere come risulta un libro senza di esso. I libri continuano
a usarlo, e tornerà a funzionare quando rimetterai la spunta.

**Delete Lorebook** rimuove il lorebook dai tuoi elenchi. I libri che lo usavano non ne ricevono più le voci, e i lorebook
che lo includevano come sotto-lorebook lo saltano. I dati restano nel database finché un amministratore non esegue la
[Pulizia](../administration/cleanup.md), e fino ad allora puoi ripristinare il lorebook dal [Cestino](../trash.md); le copie nei [backup dei libri](../books/backups.md) e nei file esportati non sono
interessate.
