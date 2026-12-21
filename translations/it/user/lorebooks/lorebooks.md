---
label: Creare i lorebook
order: 100
---

# Creare i lorebook

<a id="the-lorebook-editor"></a>

## L'editor dei lorebook

Apri la scheda **Lorebook**. L'editor mostra un lorebook alla volta; sceglilo nel campo **Lorebook** in alto.
I lorebook appartengono al tuo account: gli altri utenti non li vedono, a meno che tu non ne [condivida](#sharing-a-lorebook) uno.

La barra degli strumenti ha due righe, che vanno a capo su più righe in una finestra stretta: la prima per i lorebook (da **Lorebook** a **Tagga i lorebook**), la seconda per le voci del lorebook selezionato (da **Aggiungi voce** ad **Aggiorna**).

| Pulsante | |
|---|---|
| **Lorebook** | Seleziona il lorebook da modificare. |
| **Solo i lorebook radice** | Elenca solo i lorebook che non sono sotto-lorebook di un altro (il lorebook selezionato resta nell'elenco). |
| **Aggiungi lorebook** | Crea un nuovo lorebook chiamato *New Lorebook* e lo seleziona. |
| Clone (icona con due fogli) | Fa una copia del lorebook selezionato: chiede il nome (quello dell'originale con *(Copy)*) e seleziona la copia. La copia ha le stesse voci (con le loro impostazioni, i tag e i tag negativi), i tag, la descrizione e i dati delle estensioni. I sotto-lorebook non vengono copiati, la copia usa gli stessi. L'originale non viene modificato. |
| **Elimina lorebook** | Elimina il lorebook selezionato (dopo conferma). |
| Import (icona del file) | **Importa un lorebook di Marginalia**, **Importa da SillyTavern**, **Importa da un archivio** (uno zip di file `.md`) o **Importa da un altro utente** (un lorebook che un altro utente [condivide](#sharing-a-lorebook)), vedi [Importazione ed esportazione](import-export.md). |
| Export (icona del file) | Scarica il lorebook con i suoi sotto-lorebook, vedi [Importazione ed esportazione](import-export.md#exporting). |
| Tag (icona delle etichette) | **Tagga i lorebook**: mette un tag su molti lorebook in una volta, vedi [sotto](#tagging-many-at-once). Non è mostrato per un lorebook aperto in un libro. |
| Description (icona con le righe, l'ultima della prima riga) | **Modifica la descrizione**: apre una finestra in cui scrivere di cosa tratta il lorebook, vedi [sotto](#description). |
| **Aggiungi voce** | Aggiunge una voce al lorebook, vedi [Voci e attivazione](entries.md). |
| **Editor a schermo intero** | Apre le voci del lorebook in una finestra a schermo intero con delle schede, vedi [Modificare a schermo intero](#editing-in-full-screen). Solo su computer. |
| **Cerca e sostituisci** | Cambia un testo nel nome, nel testo e nel commento delle voci del lorebook, vedi [Cerca e sostituisci](entries.md#search-and-replace). |
| **Modifica di massa** | Apre tutte le voci del lorebook e dei suoi sotto-lorebook in un'unica tabella, vedi [Modifica di massa](#mass-edit). |
| Tag (icona delle etichette, a destra di **Cerca e sostituisci**, seconda riga) | **Tagga le voci**: mette un tag su molte voci del lorebook selezionato in una volta, vedi [sotto](#tagging-many-at-once). |
| **Anteprima dell'attivazione** | Mostra quali voci userebbe un turno con un testo che digiti, e perché, vedi [Anteprima dell'attivazione](entries.md#preview-activation). |
| **Aggiorna** | Ricarica le voci. |
| Casella di ricerca | Mostra solo le voci che contengono il testo, vedi [Cercare ed eliminare molte voci](entries.md#searching-and-deleting-many-entries). |
| **Elimina i selezionati** | Appare quando nell'elenco sono selezionate delle voci; le elimina dopo conferma. |

Sotto la barra degli strumenti ci sono le impostazioni del lorebook selezionato:

| Campo | |
|---|---|
| **Nome** | Il nome del lorebook, mostrato quando lo scegli per un libro o come sotto-lorebook. |
| **Sotto-lorebook** | Altri lorebook le cui voci sono incluse insieme a questo, vedi [sotto](#sub-lorebooks). Fai clic sul nome di un sotto-lorebook selezionato per aprirlo. |
| **Tag** | Tag dell'intero lorebook; valgono come tag di ciascuna delle sue voci, vedi [Tag](entries.md#tags). |
| **Profondità di scansione** | Da `0` a `5`: quante volte il contenuto delle voci usate viene esaminato alla ricerca dei filtri delle altre voci, vedi [Voci richiamate da altre voci](entries.md#entries-brought-in-by-other-entries). Vale per le voci del lorebook usato da un libro e per quelle dei suoi sotto-lorebook, a meno che un sotto-lorebook non abbia una propria profondità (riga successiva). |
| **Profondità di scansione come sotto-lorebook** | Vuoto, oppure da `0` a `5`: la profondità di scansione per le voci di questo lorebook quando è un sotto-lorebook di quello usato da un libro. Vuoto significa la profondità di scansione di quel lorebook, `0` che le voci di questo lorebook non vengono mai trovate tramite il contenuto di altre voci. |
| **Classificazione dei contenuti** | **Generale**, **Per adulti** o **Esplicito**: quanto è esplicito il lorebook. Un modello con un limite di classificazione dei contenuti più basso non riceve mai questo lorebook né i suoi sotto-lorebook, vedi [Classificazioni dei contenuti](#content-ratings). |
| **Attivata** | Se non è selezionata, il lorebook non contribuisce in alcun modo: né le sue voci né quelle dei suoi sotto-lorebook. |
| **Condividi con altri utenti** | Se è selezionata, gli altri utenti possono guardare il lorebook e importarne una copia, vedi [sotto](#sharing-a-lorebook). È disattivata per un nuovo lorebook. |

Sotto le impostazioni c'è la [descrizione](#description) del lorebook, quando ne ha una.

Il resto dell'editor è l'elenco delle [voci](entries.md). Tutte le modifiche vengono salvate man mano che le fai.

<a id="description"></a>

### Descrizione

La descrizione è formata da poche parole (o righe) sul lorebook: che mondo è, a cosa serve, quale libro lo usa. Fai clic sull'icona con le righe nella prima riga della barra degli strumenti, scrivila nella finestra e conferma; un testo vuoto la rimuove. Un lorebook che ha una descrizione la mostra su una sola riga sotto le impostazioni, troncata con i puntini di sospensione quando non ci sta; tieni il puntatore del mouse sulla riga per leggerla tutta. La descrizione viene copiata insieme al lorebook (clonazione, esportazione, importazione, backup) ed è il testo che gli altri utenti vedono accanto al suo nome quando lo condividi.

![La finestra della descrizione di un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Condividere un lorebook

Seleziona **Condividi con altri utenti** e ogni altro utente di questa installazione vede il lorebook in **Importa da un altro utente** (il pulsante di importazione nella prima riga della barra degli strumenti), con il nome, l'autore (il tuo nome completo, o il tuo nome di accesso se non ne hai uno) e la descrizione. Può aprire una riga per leggere le voci (comprese quelle dei sotto-lorebook) e importarne una copia. Togli la selezione e il lorebook sparisce dal suo elenco; le copie che ha già fatto restano sue.

* La condivisione è di sola lettura. Nessun altro può modificare, eliminare o usare il tuo lorebook in un libro; il lorebook resta tuo e tu lo vedi come prima.
* Un'importazione crea **nuovi lorebook dell'altro utente**: il lorebook e i suoi sotto-lorebook **condivisi**, a qualsiasi livello di profondità, con le loro voci, i tag e la descrizione, collegati come i tuoi. Le copie sono private (non condivise), ciò che fai in seguito al tuo lorebook non le raggiunge, e ciò che l'altro utente cambia non raggiunge le tue.
* **Vengono mostrati e copiati solo i sotto-lorebook che sono condivisi a loro volta.** Un sotto-lorebook non condiviso viene escluso insieme a tutto ciò che sta sotto di esso, anche a un lorebook condiviso che si trovi più in basso. Quando selezioni **Condividi con altri utenti** su un lorebook che ha sotto-lorebook non condivisi, una domanda chiede se condividere anche quelli: **Sì** condivide il lorebook e tutti i sotto-lorebook (a qualsiasi livello di profondità), **No** condivide solo il lorebook, **Annulla** non condivide nulla e lascia la casella non selezionata. Un sotto-lorebook aggiunto in seguito non è condiviso finché non lo condividi.
* Togliendo la selezione dalla casella interrompi la condivisione solo di quel lorebook; i suoi sotto-lorebook restano condivisi (e compaiono per conto proprio nell'elenco degli altri) finché non la togli anche a loro.
* I lorebook eliminati, le copie di lavoro degli agenti e i tuoi stessi lorebook non sono elencati, e non viene elencato nulla di un utente che è stato eliminato.

Sotto le impostazioni è mostrata la stima dei token delle voci attivate del lorebook. Il link **Conta con i sotto-libri** accanto a essa somma
i token delle voci attivate del lorebook e di tutti i suoi sotto-lorebook, a qualsiasi livello di profondità, e mostra il totale lì accanto. Come quando
si scrive una storia, un sotto-lorebook disattivato viene escluso insieme ai lorebook che stanno sotto di esso, e un lorebook che è sotto-lorebook in più punti conta una volta sola.
Il totale è un conteggio del momento in cui fai clic: se modifichi una voce scompare, fai di nuovo clic per ricontare.

Un lorebook di un libro su cui lavora un agente è mostrato in sola lettura (vedi [Agenti](../agents.md)), senza **Aggiungi voce**, **Cerca e sostituisci**, **Modifica di massa**, **Elimina lorebook** e le impostazioni; **Aggiungi lorebook**, importazione, esportazione e **Aggiorna** restano, così puoi sempre iniziare un altro lorebook.
<a id="mass-edit"></a>

## Modifica di massa

**Modifica di massa** apre una finestra con tutte le voci del lorebook selezionato **e dei suoi sotto-lorebook** (a qualsiasi profondità) in un'unica tabella,
ordinate in base all'**Ordine** delle voci (le voci con lo stesso ordine sono ordinate per lorebook, poi per nome). Serve a riordinare un lorebook di grandi dimensioni:

- Modifica direttamente, come nell'editor, la casella *enabled*, il **Nome della voce**, l'**Ordine**, i **Tag**, la **Modalità di filtro**, il **Filtering**, la **Modalità di inserimento**, i
  **Negative Tags**, l'**Activation Context** con le sue **Parti**, l'intervallo di parti (**Dal messaggio** e **Al messaggio**, vuoti: nessun limite) e
  la **Nota** di una voce. Ogni voce occupa una riga; la tabella scorre verso il basso (e di lato quando la
  finestra è stretta). La riga si sposta nella sua nuova posizione quando cambi l'ordine. Il testo di una voce è abbreviato nella tabella; apri la voce nel
  lorebook per leggerlo o modificarlo per intero.
- La casella **Lorebook** di una riga indica in quale lorebook si trova la voce. Scegline un altro (il lorebook stesso o uno qualsiasi dei suoi sotto-lorebook) per spostarvi la voce.
- Per spostare molte voci, spuntale (la casella nell'intestazione le spunta tutte), scegli **Sposta nel lorebook** in basso e premi **Sposta i selezionati**.
- Per eliminare molte voci, spuntale e premi **Elimina le spuntate**; chiede conferma una sola volta e le sposta nel [cestino](../trash.md).
- Un lorebook su cui sta lavorando un agente è bloccato: le sue voci sono in grigio e non possono essere modificate né spostate, e non è possibile spostarvi
  nulla. Il controllo viene fatto per ciascun lorebook, quindi un lorebook può essere libero mentre uno dei suoi sotto-lorebook è bloccato (perché è usato da un altro libro).
  **Aggiorna** rilegge la finestra per vedere se un blocco è stato rimosso.

Il lorebook nell'editor viene aggiornato quando la finestra viene chiusa dopo una modifica.

![Modifica di massa di un lorebook e dei suoi sotto-lorebook](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Modifica a schermo intero

**Editor a schermo intero** (seconda riga della barra degli strumenti) apre il lorebook selezionato in una finestra che occupa lo schermo, per lavorare
sulle voci lunghe (il pulsante di espansione nella riga di una voce apre la finestra su quella voce); la scheda *Lorebook* della finestra di un libro ha lo stesso pulsante, per il lorebook mostrato lì. La finestra ha come titolo il nome del lorebook. È un insieme di schede come quelle dell'[editor della storia](../books/story-editor.md): trascina una scheda per affiancarla o
metterla sotto un'altra, e trascina i divisori tra di esse.

![L'editor del lorebook a schermo intero: l'elenco delle voci e due voci aperte in schede](../../images/lorebook-fullscreen.png)

- La scheda **Voci** elenca le voci, con la casella di ricerca e i filtri per tag e stato della pagina del lorebook,
  **Aggiungi voce**, **Modifica di massa**, **Tagga le voci**, **Anteprima dell'attivazione** e **Aggiorna** (la modifica di massa e i tag mostrano le loro
  modifiche anche nelle schede aperte). Con **Includi i sotto-lorebook** elenca anche le voci dei
  [sotto-lorebook](#sub-lorebooks), ciascuna con il nome del suo lorebook; **Aggiungi voce** aggiunge allora la voce al lorebook
  scelto accanto, e la scheda di una voce di questo tipo ne indica il lorebook. Non si può chiudere. Ogni riga ha tre pulsanti:
  - **Apri** (icona a forma di penna, o anche un doppio clic sulla riga) mostra la voce nella scheda di voce usata per ultima oppure, se non ce n'è nessuna,
    ne apre una in una colonna a destra dell'elenco;
  - **Apri in una nuova scheda** (icona a forma di freccia) aggiunge una scheda per la voce, accanto alla scheda di voce usata per ultima;
  - **Elimina** (icona a forma di cestino) elimina la voce dopo conferma e ne chiude la scheda.

  Una voce è aperta al massimo in una scheda: se la riapri, viene mostrata la scheda che ha già.
- Una **scheda di voce** ha, dall'alto: **Nome**, **Ordine**, **Classificazione dei contenuti** e **Attivata**; **Impostazioni**, un pannello che puoi comprimere,
  con le altre impostazioni della voce (modalità di filtro e filtro, modalità di inserimento, contesto e parti di attivazione,
  tag e tag negativi, l'intervallo di parti, le caselle di controllo della ricorsione e la condizione, vedi
  [Voci e attivazione](entries.md)); poi le [sezioni](entries.md#sections) del contenuto (le schede e **Aggiungi sezione**) e il
  **contenuto** della sezione aperta in un editor Markdown (ogni scheda ricorda se mostra il testo, il
  testo e l'anteprima, oppure l'anteprima, anche quando la finestra viene riaperta), con accanto la **nota** quando
  **Mostra la nota** è selezionata. L'occhio apre l'[anteprima dell'attivazione](entries.md#preview-activation) per questa voce. La riga in basso mostra i token stimati del contenuto e, in rosso, cosa c'è di sbagliato nel suo
  template (viene salvato comunque). Chiudi una scheda con la sua **×**.

  ![Una scheda di voce con due sezioni: è aperta la seconda, Diary, classificata Mature](../../images/lorebook-fullscreen-sections.png)

- **Immagini nelle voci.** Incolla un'immagine nel contenuto, trascinacela sopra oppure scegline una con il pulsante immagine della barra degli strumenti
  (PNG, JPEG, GIF o WebP, fino a 10 MB). Viene archiviata con i tuoi file (la scheda *Risorse*) e nel contenuto compare una
  riga come `![Map](resource:…)` nel punto in cui si trovava il cursore; l'anteprima mostra l'immagine, e il testo tra parentesi quadre è la sua didascalia.
  Elimina la riga per togliere l'immagine dalla voce. Il modello legge la voce senza queste righe. Le immagini
  vengono inviate solo quando le impostazioni del modello indicano *Multimodale (accetta immagini)* (vedi [Provider di inferenza](../inference-providers.md)).
  Le immagini viaggiano con il lorebook: un clone, una copia di un lorebook condiviso, un file di lorebook esportato e il backup di un libro
  con i suoi file le includono, e la copia riceve immagini proprie. L'esportazione per SillyTavern e le esportazioni dei libri le
  escludono. La scheda *Lorebook* della storia le mostra sotto il testo della voce. Quando le immagini vengono inviate, una generazione le conta
  nello spazio del prompt (alla storia scritta fin lì ne resta meno), nell'*Utilizzo dei token* della parte e nei token della
  voce in *Utilizzo del lore*: Anthropic e Google le contano con esattezza, per gli altri modelli Marginalia stima circa un token
  ogni 750 pixel dell'immagine così come viene inviata (un'immagine grande viene prima ridotta a 1568 pixel sul lato più lungo). Le
  stime dell'editor del lorebook, della vista del lorebook e dell'anteprima dell'attivazione contano le immagini allo stesso modo (come se il
  modello le ricevesse) e il testo senza le righe delle immagini.
- **Saltare da una voce all'altra.** Fai Ctrl+clic (Cmd+clic su Mac) sul nome o su una parola chiave di un'altra voce nel contenuto, nel
  testo o nell'anteprima, per aprire quella voce nella scheda usata per ultima; aggiungendo Shift si apre in una nuova scheda. La
  riga in basso elenca anche, dopo **Citato in:**, le voci il cui contenuto nomina questa; fai clic su una per aprirla,
  Shift+clic per una nuova scheda. Una voce è nominata dal suo nome e dalle parole del suo filtro (ogni parola chiave, l'intero testo di
  un filtro *Testo*, ciò che corrisponde a un'espressione regolare), come parole intere, senza distinzione tra maiuscole e minuscole. È un comportamento simile a quello che
  segue la [ricorsione](entries.md), ma non identico: la ricorsione trova una parola chiave anche all'interno di una parola più lunga, richiede tutte le
  parole chiave di un filtro *AND* e controlla i tag e la condizione.
- L'editor Markdown ha una barra degli strumenti (grassetto, corsivo, barrato, una linea, titoli, citazione, codice, blocco di codice, tabella e i
  tre tipi di elenco) e, a destra, le viste *modifica*, *modifica con anteprima* (quella predefinita) e *anteprima*. Funzionano i soliti
  tasti (Ctrl+B, Ctrl+I...); Tab passa al campo successivo invece di inserire un rientro. Quello che scrivi viene salvato quando smetti
  di digitare per un momento e quando lasci l'editor.
- L'intestazione mostra i token stimati delle voci attivate, **Conta con i sotto-libri** e **Search and
  replace**, che mostra il testo sostituito anche nelle schede aperte.

Tutte le modifiche vengono salvate man mano che le fai, quindi con **Chiudi** non si perde nulla. La finestra ricorda come l'hai lasciata, per ciascun lorebook:
la volta successiva si apre con le stesse voci nelle stesse schede, disposte allo stesso modo (le voci eliminate nel frattempo vengono escluse). La pagina del lorebook mostra di nuovo le voci quando la
finestra viene chiusa.

**Modifiche fatte altrove.** Una modifica in una scheda viene salvata nella voce così come è memorizzata in quel momento, quindi ciò che è stato cambiato
altrove (la pagina del lorebook, la modifica di massa, un'altra finestra) negli *altri* campi della voce rimane, e la scheda lo mostra.
Se il **contenuto** o la **nota** sono stati cambiati altrove da quando la scheda li ha mostrati, il tuo testo non viene salvato sopra: la riga in
basso lo segnala, con **Mantieni il mio testo** (salva comunque il tuo) e **Carica il testo salvato** (scarta il tuo). Una voce eliminata altrove
ha la sua scheda chiusa.
La finestra segue anche ciò che viene salvato mentre è aperta: quando un agente o un'altra finestra (un'altra scheda del browser, la
scheda lorebook della storia) salva o elimina una voce, l'elenco viene ricaricato e la scheda di quella voce la mostra com'è
ora (la scheda di una voce eliminata si chiude). Una scheda il cui testo è in attesa di **Mantieni il mio testo** o di **Carica il testo salvato** viene lasciata
com'è finché non rispondi. Una modifica salvata nello stesso secondo in cui scrivi può comunque incrociarsi con la tua: in quel caso la riga in basso chiede come sopra.

**Agenti.** La finestra non viene proposta mentre un agente lavora su un libro che usa il lorebook. Se un'esecuzione parte mentre la
finestra è aperta, la finestra diventa di sola lettura alla tua modifica successiva o quando cambi scheda: una barra indica l'agente (e segnala
quando non è stato possibile salvare la tua ultima modifica). Metti in pausa o arresta l'esecuzione, poi fai clic su **Controlla di nuovo**: le voci vengono caricate come
le ha lasciate l'esecuzione e puoi tornare a modificarle.

Anche le estensioni [Lore Generator](../extensions/lore-generator.md) e [Lorebook VCS](../extensions/lorebook-vcs.md) funzionano
qui: la bacchetta si trova nelle righe dell'elenco e nella riga del nome di una scheda di voce, il pannello delle revisioni è sopra l'elenco e
la barra delle revisioni di una voce è nella sua scheda.
<a id="tagging-many-at-once"></a>

## Taggare molti elementi insieme

I due pulsanti dei tag nella barra degli strumenti aprono un'unica finestra che applica un tag a molti elementi, o lo rimuove: **Tagga i lorebook** elenca
i tuoi lorebook, **Tagga le voci** le voci del lorebook selezionato. Scegli il **Tag** (o scrivine uno nuovo e premi Enter);
l'elenco mostra ogni elemento con i suoi tag, e gli elementi che hanno il tag scelto compaiono per primi, con il tag evidenziato. I pulsanti
**+** e **-** di una riga applicano o rimuovono il tag per quell'elemento; seleziona più elementi (la casella nell'intestazione li seleziona tutti) e
usa **Applica il tag a quelli selezionati** o **Rimuovi il tag da quelli selezionati** in basso per farlo su tutti. Un elemento
su cui sta lavorando un agente (un lorebook di un libro con un agente in esecuzione, e quindi tutte le sue voci) è in grigio e non si può modificare
finché l'esecuzione non viene messa in pausa o fermata. La finestra permette di taggare anche i [libri](../books/managing-books.md#tagging-many-books-at-once).
I tag che applica alle voci sono quelli normali, vedi [Tag](entries.md#tags); i tag negativi si impostano sulla voce stessa.

![Taggare le voci di un lorebook](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Usare un lorebook in un libro

Apri il libro e la sua scheda **Lorebook**, poi scegli il lorebook nel campo **Lorebook**. L'editor sottostante mostra il
lorebook, così puoi aggiungere e modificare voci mentre scrivi. Svuota il campo per scrivere senza lorebook.

Un libro usa un solo lorebook. Per usarne diversi, crea un lorebook che li includa come sotto-lorebook e usa quello.

Lo stesso lorebook può essere usato da un numero qualsiasi di libri. Le modifiche che gli apporti valgono per tutti a partire dalla successiva parte
generata; le parti già scritte conservano il lore con cui sono state scritte.

<a id="sub-lorebooks"></a>

## Sotto-lorebook

**Sotto-lorebook** include in questo lorebook le voci di altri lorebook. Una configurazione tipica:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- I sotto-lorebook possono avere a loro volta dei sotto-lorebook; tutti i livelli vengono inclusi.
- Un lorebook può essere sotto-lorebook di diversi lorebook. Quando viene raggiunto più di una volta, le sue voci vengono comunque usate
  una sola volta.
- Un lorebook non può includere se stesso, né direttamente né tramite altri lorebook: una scelta del genere viene rifiutata con
  *Impossibile selezionare il sotto-lorebook: rilevato un ciclo.*
- Un sotto-lorebook disattivato viene escluso insieme a tutto ciò che include.

![Un lorebook con due sotto-lorebook: i token con e senza di essi](../../images/lorebook-sub-lorebooks.png)

Le voci di tutti i lorebook inclusi vengono riunite e ordinate in base al loro [ordine](entries.md#order-and-insertion),
indipendentemente dal lorebook da cui provengono.

<a id="content-ratings"></a>

## Classificazione dei contenuti

Alcuni provider rifiutano i contenuti espliciti, oppure potresti non voler inviarli a loro, mentre un modello sul tuo server può
ricevere tutto. La classificazione dei contenuti permette a un solo lorebook di servire entrambi: tieni le parti esplicite in sotto-lorebook a sé, classificali
e assegna un limite ai modelli.

- Ogni lorebook ha una **Classificazione dei contenuti** nell'[editor](#the-lorebook-editor): **Generale** (il valore predefinito), **Per adulti**
  o **Esplicito**.
- Ogni modello ha un **Limite di classificazione dei contenuti** nelle sue [impostazioni](../inference-providers.md#adding-a-provider); se è vuoto,
  non c'è alcun limite.
- Un modello non riceve mai un lorebook classificato oltre il suo limite, né nulla di ciò che sta sotto quel lorebook. Questo vale per ogni sotto-lorebook
  al di sotto di esso, a qualsiasi profondità, anche per uno che è sotto-lorebook anche di un lorebook visibile al modello.

Una configurazione tipica:

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Un modello cloud con il limite **Generale** scrive con *Saga*, *Characters* e *Places*; un modello locale senza limite
riceve anche *Characters (18+)*.

Il limite conta ovunque il lore venga inviato a un modello: la [generazione](../books/story-editor.md), i riassunti, le annotazioni e
le riscritture, i template che eseguono un comando, gli [agenti](../agents.md#content-ratings) e le estensioni che inviano lore
(la scaletta dell'arco narrativo, i generatori di immagini e di manga, i tracker, il generatore di lore, le query collaterali, il revisore, il
convertitore per SillyTavern, il progettista di lingue inventate). Un'estensione che invierebbe solo lore che il modello non può ricevere lo segnala
invece di procedere. Un agente vede solo ciò che tutti i suoi
modelli possono ricevere: i lorebook oltre il limite non compaiono nei suoi elenchi, nelle sue ricerche o nelle sue sostituzioni, e non può aprirli
tramite il loro identificativo. Inoltre non può eliminare o unire un lorebook che ha sotto-lorebook di questo tipo.

Il lore non passa mai a un lorebook con una classificazione più bassa di quello da cui proviene: spostare, copiare o unire una voce o un
lorebook in uno con classificazione più bassa viene rifiutato, quindi, se è ciò che vuoi, cambia prima la classificazione. Un lorebook copiato da un agente
riceve la classificazione che il suo originale aveva nel punto in cui si trovava (anche quando derivava da un lorebook sopra di esso). La classificazione segue
cloni, esportazioni, importazioni, backup e copie di lavoro degli agenti.

<a id="ratings-of-entries-and-sections"></a>

### Classificazione di voci e sezioni

Una voce può avere una classificazione dei contenuti propria (la **Classificazione dei contenuti** della voce), e il suo contenuto può essere suddiviso in
[sezioni](entries.md#sections), ciascuna con una classificazione. Così un personaggio può avere nella stessa voce una descrizione generale e una sezione
esplicita:

- Un modello non riceve mai una voce classificata oltre il suo limite.
- Delle altre voci riceve solo le sezioni consentite: per una sezione conta la più alta tra la sua classificazione e quella
  della voce. Una voce le cui sezioni sono tutte oltre il limite non viene inviata affatto (nemmeno come voce vuota).
- La classificazione del lorebook conta comunque per prima: una voce di un lorebook che il modello non riceve non viene mai inviata, qualunque sia
  la sua classificazione.

<a id="disabling-and-deleting"></a>

## Disattivare ed eliminare

Deseleziona **Attivata** per spegnere un lorebook per un po', per esempio per vedere come si legge un libro senza di esso. I libri continuano
a usarlo, e torna a funzionare quando lo selezioni di nuovo.

**Elimina lorebook** rimuove il lorebook dai tuoi elenchi. I libri che lo usavano non ricevono più le sue voci, e i lorebook
che lo includevano come sotto-lorebook lo saltano. I dati restano nel database finché un amministratore non esegue la
[pulizia](../administration/cleanup.md), e fino ad allora puoi ripristinare il lorebook dal [Cestino](../trash.md); le copie nei [backup dei libri](../books/backups.md) e nei file esportati non vengono
toccate.
