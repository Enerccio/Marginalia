---
label: Creare lorebook
order: 100
---

# Creare lorebook

<a id="the-lorebook-editor"></a>

## L'editor dei lorebook

Apri la scheda **Lorebook**. L'editor mostra un lorebook alla volta; scegline uno nel campo **Lorebook** in alto.
I lorebook appartengono al tuo account: gli altri utenti non li vedono, a meno che tu non ne [condivida](#sharing-a-lorebook) uno.

La barra degli strumenti ha due righe, che vanno a capo su più righe in una finestra stretta: la prima per i lorebook (da **Lorebook** a **Tagga i lorebook**), la seconda per le voci del lorebook selezionato (da **Aggiungi voce** a **Aggiorna**).

| Pulsante | |
|---|---|
| **Lorebook** | Seleziona il lorebook da modificare. |
| **Solo i lorebook radice** | Elenca solo i lorebook che non sono sotto-lorebook di un altro (il lorebook selezionato resta nell'elenco). |
| **Aggiungi lorebook** | Crea un nuovo lorebook di nome *New Lorebook* e lo seleziona. |
| Clona (icona con due fogli) | Crea una copia del lorebook selezionato: chiede il nome (quello dell'originale con *(Copy)*) e seleziona la copia. La copia ha le stesse voci (con le loro impostazioni, i tag e i tag negativi), i tag, la descrizione e i dati delle estensioni. I suoi sotto-lorebook non vengono copiati: la copia usa gli stessi. L'originale non viene modificato. |
| **Elimina lorebook** | Elimina il lorebook selezionato (dopo la conferma). |
| Importa (icona con un file) | **Importa un lorebook di Marginalia**, **Importa da SillyTavern**, **Importa da un archivio** (uno zip di file `.md`) oppure **Importa da un altro utente** (un lorebook che un altro utente [condivide](#sharing-a-lorebook)); vedi [Importazione ed esportazione](import-export.md). |
| Esporta (icona con un file) | Scarica il lorebook con i suoi sotto-lorebook; vedi [Importazione ed esportazione](import-export.md#exporting). |
| Tag (icona dei tag) | **Tagga i lorebook**: applica un tag a molti lorebook in una volta sola; vedi [più avanti](#tagging-many-at-once). Non è mostrato per un lorebook aperto in un libro. |
| Descrizione (icona con le righe, l'ultima della prima riga) | **Modifica la descrizione**: apre una finestra per scrivere di cosa parla il lorebook; vedi [più avanti](#description). |
| **Aggiungi voce** | Aggiunge una voce al lorebook; vedi [Voci e attivazione](entries.md). |
| **Editor a schermo intero** | Apre le voci del lorebook in una finestra a schermo intero con schede; vedi [Modificare a schermo intero](#editing-in-full-screen). Solo su desktop. |
| **Cerca e sostituisci** | Cambia un testo nel nome, nel testo e nel commento delle voci del lorebook; vedi [Cerca e sostituisci](entries.md#search-and-replace). |
| **Modifica di massa** | Apre in un'unica tabella tutte le voci del lorebook e dei suoi sotto-lorebook; vedi [Modifica di massa](#mass-edit). |
| Tag (icona dei tag, a destra di **Cerca e sostituisci**, seconda riga) | **Tagga le voci**: applica un tag a molte voci del lorebook selezionato in una volta sola; vedi [più avanti](#tagging-many-at-once). |
| **Anteprima dell'attivazione** | Mostra quali voci userebbe un turno con un testo che scrivi e perché; vedi [Anteprima dell'attivazione](entries.md#preview-activation). |
| **Aggiorna** | Ricarica le voci. |
| Casella di ricerca | Mostra solo le voci che contengono il testo; vedi [Cercare ed eliminare molte voci](entries.md#searching-and-deleting-many-entries). |
| **Elimina i selezionati** | Compare quando nell'elenco sono selezionate delle voci; le elimina dopo la conferma. |

Sotto la barra degli strumenti ci sono le impostazioni del lorebook selezionato:

| Campo | |
|---|---|
| **Nome** | Il nome del lorebook, mostrato quando lo scegli per un libro o come sotto-lorebook. |
| **Sotto-lorebook** | Altri lorebook le cui voci sono incluse insieme a quelle di questo; vedi [più avanti](#sub-lorebooks). Fai clic sul nome di un sotto-lorebook selezionato per aprirlo. |
| **Tag** | I tag dell'intero lorebook; valgono come tag di ciascuna delle sue voci, vedi [Tag](entries.md#tags). |
| **Profondità di scansione** | Da `0` a `5`: quante volte il contenuto delle voci usate viene cercato per i filtri delle altre voci; vedi [Voci richiamate da altre voci](entries.md#entries-brought-in-by-other-entries). Vale per le voci del lorebook che un libro usa e per quelle dei suoi sotto-lorebook, a meno che un sotto-lorebook non abbia una profondità propria (riga successiva). |
| **Profondità di scansione come sotto-lorebook** | Vuoto, oppure da `0` a `5`: la profondità di scansione per le voci di questo lorebook quando è un sotto-lorebook di quello usato da un libro. Vuoto significa la profondità di scansione di quel lorebook, `0` che le voci di questo lorebook non vengono mai trovate tramite il contenuto delle altre. |
| **Classificazione dei contenuti** | **Generale**, **Per adulti** o **Esplicito**: quanto è esplicito il lorebook. Un modello il cui limite di classificazione dei contenuti è più basso non riceve mai questo lorebook né i suoi sotto-lorebook; vedi [Classificazione dei contenuti](#content-ratings). |
| **Attivata** | Se deselezionata, il lorebook non contribuisce in alcun modo: né con le sue voci né con quelle dei suoi sotto-lorebook. |
| **Condividi con altri utenti** | Se selezionata, gli altri utenti possono consultare il lorebook e importarne una copia; vedi [più avanti](#sharing-a-lorebook). Disattivata per un nuovo lorebook. |

Sotto le impostazioni c'è la [descrizione](#description) del lorebook, se ne ha una.

Il resto dell'editor è l'elenco delle [voci](entries.md). Tutte le modifiche vengono salvate man mano che le fai.

<a id="description"></a>

### Descrizione

La descrizione è qualche parola (o riga) sul lorebook: di quale mondo si tratta, a cosa serve, quale libro lo usa. Fai clic sull'icona con le righe nella prima riga della barra degli strumenti, scrivila nella finestra e conferma; un testo vuoto la rimuove. Un lorebook che ha una descrizione la mostra su una sola riga sotto le sue impostazioni, tagliata con i puntini di sospensione dove non c'è spazio; appoggia il puntatore del mouse sulla riga per leggerla tutta. La descrizione viene copiata insieme al lorebook (clonazione, esportazione, importazione, backup) ed è il testo che gli altri utenti vedono accanto al suo nome quando lo condividi.

![La finestra della descrizione di un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Condividere un lorebook

Seleziona **Condividi con altri utenti** e ogni altro utente di questa installazione vede il lorebook in **Importa da un altro utente** (il pulsante di importazione nella prima riga della barra degli strumenti), con il suo nome, il suo autore (il tuo nome completo, oppure il tuo login se non ne hai uno) e la sua descrizione. Può aprire una riga per leggere le voci (e quelle dei sotto-lorebook) e importarne una copia. Deseleziona la casella e il lorebook sparisce dal loro elenco; le copie che hanno già fatto restano loro.

* La condivisione è di sola lettura. Nessun altro può modificare o eliminare il tuo lorebook, né usarlo in un libro; il lorebook resta tuo e lo vedi come prima.
* Un'importazione crea **nuovi lorebook dell'altro utente**: il lorebook e i suoi sotto-lorebook **condivisi**, a qualunque profondità, con le loro voci, i tag e la descrizione, collegati come i tuoi. Le copie sono private (non condivise); ciò che farai in seguito al tuo lorebook non le raggiunge, e ciò che modificano loro non raggiunge il tuo.
* **Vengono mostrati e copiati solo i sotto-lorebook che sono a loro volta condivisi.** Un sotto-lorebook non condiviso viene escluso insieme a tutto ciò che sta sotto di esso, anche un lorebook condiviso che si trova più in basso. Quando selezioni **Condividi con altri utenti** su un lorebook che ha sotto-lorebook non condivisi, una domanda chiede se condividere anche questi: **Sì** condivide il lorebook e tutti i suoi sotto-lorebook (a qualunque profondità), **No** condivide solo il lorebook, **Annulla** non condivide nulla e lascia la casella deselezionata. Un sotto-lorebook che aggiungi in seguito non è condiviso finché non lo condividi.
* Deselezionare la casella interrompe la condivisione soltanto di quel lorebook; i suoi sotto-lorebook restano condivisi (e compaiono da soli nell'elenco degli altri) finché non deselezioni anche loro.
* I lorebook eliminati, le copie di lavoro degli agenti e i tuoi lorebook non sono elencati, e non viene elencato nulla per un utente che è stato eliminato.

Sotto le impostazioni viene mostrata la stima dei token delle voci attivate del lorebook. Il link **Conta con i sotto-libri** accanto aggiunge i token delle voci attivate del lorebook e di tutti i suoi sotto-lorebook, a qualunque profondità, e mostra il totale accanto. Come quando si scrive una storia, un sotto-lorebook disattivato viene escluso insieme ai lorebook che stanno sotto di esso, e un lorebook che è sotto-lorebook in più punti viene contato una sola volta. Il totale è un conteggio del momento in cui fai clic: se modifichi una voce, scompare; fai di nuovo clic per contare ancora.

Il lorebook di un libro su cui lavora un agente viene mostrato in sola lettura (vedi [Agenti](../agents.md)), senza **Aggiungi voce**, **Cerca e sostituisci**, **Modifica di massa**, **Elimina lorebook** e le impostazioni; **Aggiungi lorebook**, l'importazione, l'esportazione e **Aggiorna** restano, così puoi sempre iniziare un altro lorebook.
<a id="mass-edit"></a>

## Modifica di massa

**Modifica di massa** apre una finestra con tutte le voci del lorebook selezionato **e dei suoi sotto-lorebook** (a qualsiasi profondità) in un'unica tabella,
ordinate per **Ordine** delle voci (le voci con lo stesso ordine sono disposte per lorebook, poi per nome). Serve a mettere in ordine un lorebook di grandi dimensioni:

- Modifica sul posto la casella *abilitata*, il **Nome della voce**, l'**Ordine**, i **Tag**, la **Modalità di filtro**, il **Filtering**, la **Modalità di inserimento**, i
  **Negative Tags**, l'**Activation Context** con le sue **Parti**, l'intervallo di parti (**Dal messaggio** e **Al messaggio**, vuoto: nessun limite) e
  la **Nota** di una voce, come nell'editor. Ogni voce occupa una riga; la tabella scorre verso il basso (e di lato quando la
  finestra è stretta). La riga si sposta nella sua nuova posizione quando cambi l'ordine. Il testo di una voce è abbreviato nella tabella; apri la voce nel
  lorebook per leggerlo o modificarlo per intero.
- La casella **Lorebook** di una riga indica in quale lorebook si trova la voce. Scegline un altro (il lorebook stesso o uno qualsiasi dei suoi sotto-lorebook) per spostarvi la voce.
- Per spostare molte voci, spuntale (la casella nell'intestazione le spunta tutte), scegli **Sposta nel lorebook** in basso e premi **Sposta i selezionati**.
- Per eliminare molte voci, spuntale e premi **Elimina i selezionati**; viene chiesta una sola conferma e le voci vengono spostate nel [cestino](../trash.md).
- Un lorebook su cui lavora un agente è bloccato: le sue voci sono disattivate (in grigio) e non possono essere modificate né spostate, e al suo interno non si può spostare nulla. Il controllo è fatto per ogni lorebook, quindi un lorebook può essere libero mentre uno dei suoi sotto-lorebook è bloccato (perché è usato da un altro libro).
  **Aggiorna** rilegge la finestra per verificare se un blocco è stato rimosso.

Il lorebook nell'editor viene aggiornato quando si chiude la finestra dopo una modifica.

![Modifica di massa di un lorebook e dei suoi sotto-lorebook](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Modifica a schermo intero

**Editor a schermo intero** (seconda riga della barra degli strumenti) apre il lorebook selezionato in una finestra che riempie lo schermo, per lavorare
sulle voci lunghe (il pulsante di espansione nella riga di una voce apre la finestra su quella voce); la scheda *Lorebook* della finestra di un libro ha lo stesso pulsante, per il lorebook mostrato lì. La finestra ha come titolo il nome del lorebook. È un insieme di schede, come quello dell'[editor della storia](../books/story-editor.md): trascina una scheda per affiancarla o metterla sotto
un'altra, e trascina i divisori tra le schede.

![L'editor del lorebook a schermo intero: l'elenco delle voci e due voci aperte in schede](../../images/lorebook-fullscreen.png)

- La scheda **Voci** elenca le voci, con la casella di ricerca e i filtri per tag e stato della pagina del lorebook,
  **Aggiungi voce**, **Modifica di massa**, **Tagga le voci**, **Anteprima dell'attivazione** e **Aggiorna** (la modifica di massa e i tag mostrano
  i loro cambiamenti anche nelle schede aperte). Con **Includi i sotto-lorebook** elenca anche le voci dei
  [sotto-lorebook](#sub-lorebooks), ciascuna con il nome del proprio lorebook; **Aggiungi voce** aggiunge allora la voce al lorebook
  scelto accanto a esso, e la scheda di una tale voce indica il suo lorebook. Non può essere chiusa. Ogni riga ha tre pulsanti:
  - **Apri** (icona della matita, anche con un doppio clic sulla riga) mostra la voce nella scheda di voce usata per ultima oppure, se non ce n'è nessuna,
    ne apre una in una colonna a destra dell'elenco;
  - **Apri in una nuova scheda** (icona della freccia) aggiunge una scheda per la voce, accanto all'ultima scheda di voce usata;
  - **Elimina** (icona del cestino) elimina la voce dopo la conferma e chiude la sua scheda.

  Una voce è aperta al massimo in una scheda: riaprirla mostra la scheda che ha già.
- Una **scheda di voce** ha, dall'alto: il **Nome**, l'**Ordine**, la **Classificazione dei contenuti** e **Attivata**; **Impostazioni**, un pannello che puoi richiudere,
  con il resto delle impostazioni della voce (modalità di filtro e filtro, modalità di inserimento, contesto di attivazione e parti,
  tag e tag negativi, l'intervallo di parti, le caselle della ricorsione e la condizione, vedi
  [Voci e attivazione](entries.md)); poi le [sezioni](entries.md#sections) del contenuto (le schede e **Aggiungi sezione**) e il
  **contenuto** della sezione aperta in un editor Markdown (ogni scheda ricorda se mostra il testo, il
  testo e l'anteprima, oppure l'anteprima, anche quando la finestra viene riaperta), e accanto a esso la **nota**, quando
  **Mostra la nota** è selezionato. L'occhio apre l'[anteprima dell'attivazione](entries.md#preview-activation) per questa voce. L'ultima riga mostra i token stimati del contenuto e, in rosso, ciò che non va nel suo
  template (viene salvato comunque). Chiudi una scheda con la sua **×**.

  ![Una scheda di voce con due sezioni: la seconda, Diario, classificata Mature, è aperta](../../images/lorebook-fullscreen-sections.png)

- **Immagini nelle voci.** Incolla un'immagine nel contenuto, trascinala sopra o sceglila con il pulsante immagine della barra degli strumenti
  (PNG, JPEG, GIF o WebP, fino a 10 MB). Viene salvata insieme ai tuoi file (la scheda *Risorse*) e nel contenuto compare una
  riga come `![Map](resource:…)` dove si trovava il cursore; l'anteprima mostra l'immagine, e il testo tra parentesi quadre è la sua didascalia.
  Elimina la riga per togliere l'immagine dalla voce. Il modello legge la voce senza queste righe. Le immagini
  vengono inviate solo quando le impostazioni del modello indicano *Multimodale (accetta immagini)* (vedi [Provider di inferenza](../inference-providers.md)).
  Le immagini viaggiano con il lorebook: una copia clonata, una copia di un lorebook condiviso, un file di lorebook esportato e un backup di un libro
  con i suoi file le portano con sé, e la copia ottiene immagini proprie. L'esportazione per SillyTavern e le esportazioni del libro le lasciano
  fuori. La scheda *Lorebook* della storia le mostra sotto il testo della voce. Quando le immagini vengono inviate, una generazione le conta
  nello spazio del prompt (la storia finora ottiene meno spazio), nell'*Utilizzo dei token* della parte e nei token della
  voce in *Utilizzo del lore*: Anthropic e Google le contano con esattezza, per gli altri modelli Marginalia stima circa un token
  ogni 750 pixel dell'immagine così com'è inviata (un'immagine grande viene prima ridimensionata a 1568 pixel sul lato più lungo). Le
  stime dell'editor del lorebook, della vista del lorebook e dell'anteprima dell'attivazione contano le immagini allo stesso modo (come se il
  modello le accettasse) e il testo senza le righe delle immagini.
- **Saltare da una voce all'altra.** Ctrl+clic (Cmd+clic su Mac) sul nome o su una parola chiave di un'altra voce nel contenuto, nel
  testo o nell'anteprima, per aprire quella voce nella scheda usata per ultima; con Shift si apre in una nuova scheda. L'ultima
  riga elenca anche, dopo **Citato in:**, le voci il cui contenuto nomina questa; fai clic su una per aprirla,
  Shift+clic per una nuova scheda. Una voce è nominata dal suo nome e dalle parole del suo filtro (ogni parola chiave, l'intero testo di
  un filtro *Text*, ciò che una espressione regolare trova), come parole intere, senza distinzione tra maiuscole e minuscole. È vicino a ciò che
  la [ricorsione](entries.md) segue, ma non è lo stesso: la ricorsione trova anche una parola chiave dentro una parola più lunga, richiede tutte le
  parole chiave di un filtro *AND* e controlla i tag e la condizione.
- L'anteprima mostra ogni riga del testo su una riga a sé; i due spazi a fine riga che Markdown richiede non servono.
- L'editor Markdown ha una barra degli strumenti (grassetto, corsivo, barrato, una linea, titoli, citazione, codice, blocco di codice, tabella e i
  tre tipi di elenco) e, a destra, le viste *modifica*, *modifica con anteprima* (quella predefinita) e *anteprima*. Le scorciatoie
  consuete funzionano (Ctrl+B, Ctrl+I...); Tab passa al campo successivo invece di rientrare il testo. Ciò che scrivi viene salvato quando ti fermi
  un attimo e quando esci dall'editor.
- L'intestazione mostra i token stimati delle voci attivate, **Conta con i sotto-libri** e **Search and
  replace**, che mostra il testo sostituito anche nelle schede aperte.

Tutte le modifiche vengono salvate mentre le fai, quindi **Chiudi** non fa perdere nulla. La finestra ricorda come l'hai lasciata, per ogni lorebook:
la volta successiva si apre con le stesse voci nelle stesse schede, disposte allo stesso modo (le voci eliminate nel frattempo vengono tralasciate). La pagina del lorebook mostra di nuovo le voci quando la
finestra è chiusa.

**Modifiche fatte altrove.** Una modifica in una scheda viene salvata nella voce così com'è memorizzata in quel momento, quindi ciò che è stato cambiato
altrove (la pagina del lorebook, la modifica di massa, un'altra finestra) negli *altri* campi della voce resta, e la scheda lo mostra.
Se il **contenuto** o la **nota** sono stati cambiati altrove da quando la scheda li ha mostrati, il tuo testo non viene salvato sopra di essi: l'ultima
riga lo segnala, con **Mantieni il mio testo** (salva comunque il tuo) e **Carica il testo salvato** (scarta il tuo). Una voce eliminata altrove
chiude la sua scheda.
La finestra segue anche ciò che viene salvato mentre è aperta: quando un agente o un'altra finestra (un'altra scheda del browser, la
scheda lorebook della storia) salva o elimina una voce, l'elenco viene ricaricato e la scheda di quella voce la mostra com'è
ora (la scheda di una voce eliminata si chiude). Una scheda il cui testo attende **Mantieni il mio testo** o **Carica il testo salvato** resta
com'è finché non rispondi. Una modifica salvata nello stesso secondo in cui scrivi può comunque incrociarsi: l'ultima riga allora chiede come sopra.

**Agenti.** La finestra non è disponibile mentre un agente lavora su un libro che usa il lorebook. Se un'esecuzione parte mentre la
finestra è aperta, la finestra diventa di sola lettura alla tua modifica successiva o quando cambi scheda: una barra indica l'agente (e dice
quando l'ultima modifica non ha potuto essere salvata). Metti in pausa o ferma l'esecuzione, poi fai clic su **Controlla di nuovo**: le voci vengono caricate come le ha
lasciate l'esecuzione e puoi modificare di nuovo.

Le estensioni [Lore Generator](../extensions/lore-generator.md) e [Lorebook VCS](../extensions/lorebook-vcs.md) funzionano anche qui:
la bacchetta si trova nelle righe dell'elenco e nella riga del nome di una scheda di voce, il pannello delle revisioni è sopra l'elenco e
la barra delle revisioni di una voce è nella sua scheda.
<a id="tagging-many-at-once"></a>

## Taggare molti elementi in una volta

I due pulsanti dei tag della barra degli strumenti aprono un'unica finestra che mette un tag su molti elementi, o lo toglie: **Tagga i lorebook** elenca i tuoi lorebook, **Tagga le voci** le voci del lorebook selezionato. Scegli il **Tag** (oppure scrivine uno nuovo e premi Enter); l'elenco mostra ogni elemento con i suoi tag, e gli elementi che hanno il tag scelto compaiono per primi, con il tag evidenziato. I pulsanti **+** e **-** di una riga applicano o rimuovono il tag per quell'elemento; spunta più elementi (la casella nell'intestazione li spunta tutti) e usa **Applica il tag a quelli selezionati** o **Rimuovi il tag da quelli selezionati** in fondo per farlo con tutti insieme. Un elemento su cui sta lavorando un agente (il lorebook di un libro con un agente in esecuzione, e quindi tutte le sue voci) è in grigio e non può essere modificato finché l'esecuzione non viene messa in pausa o fermata. La finestra può taggare anche i [libri](../books/managing-books.md#tagging-many-books-at-once).
I tag che mette sulle voci sono quelli normali, vedi [Tag](entries.md#tags); i tag negativi si impostano sulla voce stessa.

![Taggare le voci di un lorebook](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Usare un lorebook in un libro

Apri il libro e la sua scheda **Lorebook**, e scegli il lorebook nel campo **Lorebook**. L'editor sottostante mostra il lorebook, così puoi aggiungere e modificare voci mentre scrivi. Svuota il campo per scrivere senza lorebook.

Un libro usa un solo lorebook. Per usarne più di uno, crea un lorebook che li includa come sotto-lorebook e usa quello.

Lo stesso lorebook può essere usato da un numero qualsiasi di libri. Le modifiche lo riguardano in tutti i libri a partire dalla prossima parte generata; le parti già scritte mantengono il lore con cui sono state scritte.

<a id="sub-lorebooks"></a>

## Sotto-lorebook

**Sotto-lorebook** include in questo lorebook le voci di altri lorebook. Una configurazione tipica:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- I sotto-lorebook possono avere a loro volta dei sotto-lorebook; vengono inclusi tutti i livelli.
- Un lorebook può essere sotto-lorebook di più lorebook. Quando viene raggiunto più di una volta, le sue voci vengono comunque usate una sola volta.
- Un lorebook non può includere sé stesso, direttamente o tramite altri lorebook: una scelta del genere viene rifiutata con
  *Impossibile selezionare il sotto-lorebook: rilevato un ciclo.*
- Un sotto-lorebook disattivato viene escluso insieme a tutto ciò che include.

![Un lorebook con due sotto-lorebook: i token con e senza di essi](../../images/lorebook-sub-lorebooks.png)

Le voci di tutti i lorebook inclusi vengono riunite e ordinate in base al loro [ordine](entries.md#order-and-insertion), indipendentemente dal lorebook da cui provengono.

<a id="content-ratings"></a>

## Classificazione dei contenuti

Alcuni provider rifiutano i contenuti espliciti, oppure potresti non volerli inviare loro, mentre un modello sul tuo server può ricevere tutto. La classificazione dei contenuti permette a un solo lorebook di servire entrambi i casi: tieni le parti esplicite in sotto-lorebook a parte, classificali e dai ai modelli un limite.

- Ogni lorebook ha una **Classificazione dei contenuti** nell'[editor](#the-lorebook-editor): **Generale** (il valore predefinito), **Per adulti** oppure **Esplicito**.
- Ogni modello ha un **Limite di classificazione dei contenuti** nelle sue [impostazioni](../inference-providers.md#adding-a-provider); vuoto significa nessun limite.
- Un modello non riceve mai un lorebook con classificazione superiore al suo limite, né nulla di ciò che si trova sotto quel lorebook. Questo vale per ogni sotto-lorebook al di sotto, a qualsiasi profondità, anche per uno che è sotto-lorebook di un lorebook che il modello vede comunque.

Una configurazione tipica:

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Un modello cloud con il limite **Generale** scrive con *Saga*, *Characters* e *Places*; un modello locale senza limite riceve anche *Characters (18+)*.

Il limite vale ovunque il lore venga inviato a un modello: la [generazione](../books/story-editor.md), i riassunti, le annotazioni e le riscritture, i template che eseguono un comando, gli [agenti](../agents.md#content-ratings) e le estensioni che inviano lore (lo schema dell'arco narrativo, i generatori di immagini e di manga, i tracker, il generatore di lore, le query laterali, il revisore, il convertitore SillyTavern, il progettista di lingue inventate). Un'estensione che invierebbe soltanto lore che il modello non può ricevere lo segnala invece di inviarlo. Un agente vede solo ciò che possono ricevere tutti i suoi modelli: i lorebook sopra indicati non compaiono nei suoi elenchi, nelle sue ricerche né nelle sue sostituzioni, e non può aprirli tramite il loro handle. Non può nemmeno eliminare o unire un lorebook che abbia tali sotto-lorebook.

Il lore non passa mai a un lorebook con classificazione inferiore a quella del lorebook di origine: spostare, copiare o unire una voce o un lorebook in uno con classificazione inferiore viene rifiutato, quindi cambia prima la classificazione se è davvero ciò che vuoi. Un lorebook copiato da un agente riceve la classificazione che l'originale aveva lì (anche quando proveniva da un lorebook sopra di esso). La classificazione segue i cloni, le esportazioni, le importazioni, i backup e le copie di lavoro degli agenti.

<a id="ratings-of-entries-and-sections"></a>

### Classificazione di voci e sezioni

Una voce può avere una propria classificazione dei contenuti (la **Classificazione dei contenuti** della voce), e il suo contenuto può essere suddiviso in [sezioni](entries.md#sections), ciascuna con una classificazione. Così un personaggio può avere una descrizione generale e una sezione esplicita nella stessa voce:

- Un modello non riceve mai una voce con classificazione superiore al suo limite.
- Delle altre voci riceve solo le sezioni che può ricevere: una sezione vale con la più alta tra la propria classificazione e quella della voce. Una voce le cui sezioni sono tutte sopra il limite non viene inviata affatto (nemmeno come voce vuota).
- La classificazione del lorebook conta comunque per prima: una voce di un lorebook che il modello non riceve non viene mai inviata, qualunque sia la sua classificazione.

<a id="disabling-and-deleting"></a>

## Disattivare ed eliminare

Deseleziona **Attivata** per disattivare un lorebook per un po', per esempio per vedere come si legge un libro senza di esso. I libri continuano a usarlo, e torna a funzionare quando lo selezioni di nuovo.

**Elimina lorebook** rimuove il lorebook dai tuoi elenchi. I libri che lo usavano non ricevono più le sue voci, e i lorebook che lo includevano come sotto-lorebook lo saltano. I dati restano nel database finché un amministratore non esegue la [pulizia](../administration/cleanup.md), e fino a quel momento puoi ripristinare il lorebook dal [Cestino](../trash.md); le copie nei [backup dei libri](../books/backups.md) e i file esportati non vengono toccati.
