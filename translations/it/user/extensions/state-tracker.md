---
label: State Tracker
order: 29
---

# State Tracker

Tiene traccia dello **stato** attuale dei tuoi personaggi: cosa indossano, cosa portano con sé, l'arma a portata di mano, le ferite,
l'umore o qualsiasi altra cosa tu definisca. Inserisce nel prompt lo stato dei personaggi presenti nella scena. Un modello dimentica
facilmente che la spada è andata perduta due capitoli fa o che il mantello è zuppo. Con lo State Tracker il prompt dice, per
ogni personaggio seguito presente nella scena, che cosa è vero di lui in questo momento.

!!!
Sei tu a scegliere chi seguire e che cosa tracciare di ciascuno. Al modello vengono descritti solo i personaggi che aggiungi alla scheda,
e solo finché sono tra i *personaggi presenti* della parte che si sta scrivendo. Puoi aggiornare lo stato a mano, oppure lasciare che un
modello legga la storia e proponga le modifiche (vedi [Seguire la storia](#following-the-story)).
!!!

<a id="categories"></a>

## Categorie

Una **categoria** è un singolo aspetto di un personaggio che si può tracciare. Ogni categoria ha:

- un **nome**, che è anche quello con cui la chiama il prompt (*Wearing*, *Weapon at hand*, *Carrying*);
- un **tipo**:
  - **Single value**: un solo valore breve, e un nuovo valore sostituisce quello vecchio (l'arma a portata di mano, il luogo in cui si trova).
  - **List**: voci che si aggiungono e si rimuovono una per una (ciò che porta con sé, le ferite).
  - **Description**: un unico testo che viene riscritto per intero (i vestiti, l'umore).
- un'**istruzione per il modello**: che cosa rientra nella categoria e che cosa no. Il modello la legge quando segue la
  storia.
- **Only what the text says**: se attiva, il valore cambia solo quando lo dice il testo; se disattivata, cambia anche per conseguenze ovvie (bagnato
  dopo una nuotata).
- **Say "none" when empty**: quando il personaggio non ha un valore (un'arma perduta), il prompt dice *none* invece di omettere la
  categoria.

<a id="my-categories"></a>

### Le mie categorie

Le tue categorie si trovano in **Impostazioni → Extension Settings → State Tracker**. I libri copiano da qui le proprie categorie. Finché
non le modifichi, ne hai cinque predefinite: *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* e *Mood*. Lì puoi aggiungere, modificare ed
eliminare categorie, poi premi **Salva** nella schermata Impostazioni. **Reset to the built-in categories** ripristina le
cinque categorie predefinite.

<a id="the-categories-of-a-book"></a>

### Le categorie di un libro

Un libro conserva una **copia propria** di ogni categoria che usa, così un backup o un'esportazione del libro contiene tutto, ed eliminare
una delle tue categorie non danneggia mai un libro. Il pulsante **Categories of this book** nella scheda State le elenca:

- **Add from my categories** copia nel libro una delle tue categorie.
- **New category for this book** crea una categoria che esiste solo in questo libro (il carico di una nave, una sintonia magica). Una
  categoria di questo tipo è contrassegnata come *Only in this book*. **Save to my categories** la aggiunge alle tue categorie, così possono usarla anche altri libri.
- Una copia che non è più uguale alla tua categoria è contrassegnata come *Differs from your category*. **Update from my categories**
  adotta la tua versione. Nulla viene aggiornato a tua insaputa, perché un'istruzione modificata cambia il comportamento del modello.
- La modifica di una categoria vale solo per questo libro. Il suo tipo non può cambiare finché ci sono personaggi con valori di quella categoria.
- Eliminando una categoria dal libro si eliminano i relativi valori di tutti i personaggi del libro.

<a id="the-state-tab"></a>

## La scheda State

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha una nuova scheda **State**. Tutto viene salvato nel libro man mano che
lo modifichi.

![La scheda State con un personaggio seguito](../../images/plugin-statetracker.png)

![La cronologia di un valore](../../images/plugin-statetracker-history.png)

**Track a character** chiede un **nome**, facoltativamente degli **alias** (gli altri nomi con cui il personaggio è indicato nel
campo *Present Characters* di una parte, separati da virgole) e le **categorie da tracciare**. L'elenco propone le categorie del
libro e le tue; scegliendo una delle tue, viene copiata nel libro. Per un cavallo si possono tracciare solo le *Injuries*, mentre per l'eroina
si traccia tutto.

**Import from the Character Tracker** (l'icona della persona accanto a **Track a character**) inizia a seguire i personaggi del
[Character Tracker](character-tracker.md) dello stesso libro. Elenca i personaggi che il libro non segue ancora (né come nome
né come alias) con le rispettive tagline, tutti selezionati; deseleziona quelli da escludere, controlla le **categorie da tracciare** che ogni
personaggio importato riceve (quelle del libro e le tue, come sopra) e premi **Importa**. Vengono presi solo i nomi; a un personaggio si possono
assegnare altre categorie in seguito con la matita.

Ogni personaggio seguito ha una scheda, inizialmente chiusa: aprila con la freccia sulla scheda per vedere le sue categorie, ciascuna con
il valore o i valori attuali:

- **+** imposta il valore di una categoria a valore singolo o descrittiva (il valore attuale passa alla cronologia) oppure aggiunge una voce a una lista.
- La matita modifica un valore, la croce lo **rimuove**: non è più vero, quindi passa alla cronologia e non viene inviato al modello.
- Il lucchetto contrassegna un valore come **bloccato** (una cicatrice, la spada di famiglia). Il [riordino](#tidying-the-state) non tocca i valori bloccati; la
  storia può comunque cambiarli.
- **Cronologia** mostra i valori passati della categoria con il motivo per cui sono terminati (*replaced*, *removed* o *tidied*) e, quando è stato il modello
  a chiuderli, la parte in cui l'ha letto. **Ripristina** rende di nuovo
  attuale un valore passato (per una categoria a valore singolo o descrittiva, quello attuale passa alla cronologia al suo posto). Elimina rimuove un
  valore definitivamente.

La matita del personaggio ne modifica il nome, gli alias e le categorie. Deselezionando una categoria la si nasconde, ma i suoi valori vengono conservati; selezionandola
di nuovo, ricompaiono. Il cestino smette di seguire il personaggio ed elimina tutto il suo stato.
<a id="following-the-story"></a>

## Seguire la storia

Il pannello **Processing**, in cima alla scheda State, permette a un modello di leggere la storia e capire che cosa è cambiato: un mantello inzuppato nel
fiume, una lanterna passata a qualcun altro, una spada sguainata, una lettera perduta. Il modello legge in ordine le parti del ramo attivo,
a partire dallo **Start point** (per impostazione predefinita l'inizio del libro; le parti precedenti non vengono mai lette), e ricorda fin dove è arrivato.

![Le impostazioni dell'elaborazione](../../images/plugin-statetracker-settings.png)

![La revisione delle modifiche proposte](../../images/plugin-statetracker-review.png)

- **Process now** legge le parti non ancora elaborate, **Process next part** solo la successiva. Per una serie lunga viene prima
  chiesta conferma, indicando quante richieste serviranno. Quando scorri l'elenco dei personaggi oltre questi pulsanti, **Process now**,
  **Process next part** e **Tidy the state** sono disponibili anche nella barra in cima alla scheda.
- Il modello riceve i personaggi seguiti che sono presenti nelle parti, con le loro categorie, l'istruzione di ciascuna e i
  valori attuali, e risponde con le modifiche. Ogni modifica richiede una citazione dalla parte. Le modifiche che non tornano (una categoria che il
  personaggio non segue, un valore che ha già, una citazione da una parte che non esiste) vengono scartate.
- Un pannello mostra l'avanzamento e ciò che il modello scrive mentre lo scrive; nel frattempo puoi continuare a leggere e a scrivere. Con **Ask before
  applying** attivo (l'impostazione predefinita) l'esecuzione ti aspetta: **Review changes** mostra le modifiche personaggio per personaggio, con il valore che termina
  barrato e il nuovo valore, che puoi correggere, e la citazione. Togli la spunta a ciò che è sbagliato e premi **Apply**; **Cancel**
  lascia tutto com'era, e le stesse parti vengono riproposte la volta successiva.
- Un valore letto dal modello mostra la parte da cui proviene. **Processed parts** elenca le parti che sono state lette; **Reprocess from
  here** annulla tutto ciò che è stato letto da quella parte e dalle successive (i valori che hai scritto o corretto restano) e le legge di nuovo.
  Usalo dopo aver riscritto una parte precedente. Una parte rigenerata, uno swipe o un altro ramo annullano da soli ciò che proveniva dalle parti che
  non ci sono più.

<a id="the-story-clock"></a>

### L'orologio della storia

Con **Story clock** attivo (nelle impostazioni, disattivato per impostazione predefinita) il modello segue anche il tempo della storia. Nella stessa richiesta
usata per lo stato, riferisce per ogni parte che cosa quella parte dice del tempo: *la mattina dopo*, *tre giorni più tardi*, *quella notte*,
*il quarantesimo giorno dal tuo risveglio*, *il venti di aprile*, un vago *le settimane si confusero l'una con l'altra* (segnato come approssimativo), oppure
un flashback, un ricordo o un sogno del passato, che non fa avanzare l'orologio e non cambia nulla nello stato. Il modello non
fa i conti: è il plugin a sommare i giorni.

![L'orologio della storia nelle impostazioni dell'elaborazione](../../images/plugin-statetracker-clock.png)

![Correggere a mano il tempo di una parte](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** indica l'evento da cui si contano i giorni (*the awakening*): il tempo si legge *Day 14 after the
  awakening, evening*. **Day at the start point**, **Time of day** e **Date at the start point** indicano il momento che precede la prima
  parte letta; se c'è una data, l'orologio conta anche le date (*20 April 1453*).
- Il pannello Processing mostra lo **story time** attuale, e ogni parte elaborata mostra il tempo dopo di essa. Un giorno o una data dichiarati
  sostituiscono una stima precedente. Una parte che sposta solo l'ora del giorno a un momento anteriore (dalla sera a *si svegliò alle
  prime luci*) porta l'orologio al giorno successivo.
- Il pulsante con l'orologio di una parte (o della riga dello story time, per l'ultima parte) **imposta il tempo a mano**: un punto fisso (giorno, ora
  del giorno, data) che una nuova lettura della parte non sostituisce e da cui l'orologio continua a contare. **Remove the fixed point**, nella
  stessa finestra di dialogo, fa valere di nuovo la lettura del modello.
- Nella revisione il tempo viene per primo, sotto **Story time**, con la citazione di ogni parte; togli la spunta a ciò che è sbagliato.
- Il blocco del prompt inizia con il tempo (*Story time: day 14 after the awakening, evening.*), anche quando nella scena non c'è nessun personaggio
  seguito.
- Un valore ricorda il giorno della storia in cui è stato impostato (*day 4*). Il riordino vede quanto tempo è passato da allora (*una tazza di tè, impostata 9 giorni fa*)
  ed elimina ciò che ha avuto il tempo di svanire.
- Con l'orologio attivo, ogni parte viene inviata al modello, anche quelle senza personaggi seguiti, perché qualsiasi parte può far avanzare il tempo.
- Una rielaborazione, una rigenerazione o un altro ramo annullano ciò che era stato letto dalle parti che non ci sono più, come per lo stato; i punti fissi
  che hai impostato restano.

<a id="the-log-of-automatic-changes"></a>

### Il registro delle modifiche automatiche

Ciò che viene applicato senza revisione (un'esecuzione con **Ask before applying** disattivato, il riordino automatico, un comando senza `ask`) viene
scritto in **Applied automatically** nel pannello Processing: chi, quale categoria, da quale parte (oppure *tidied*) e che cosa
è cambiato (*+ lanterna*, *− corda*, *spada corta → ascia*). Nel registro non si può modificare nulla, ma ogni riga ha un pulsante **Revert**.
Funziona come se avessi tolto la spunta alla modifica nella revisione: il valore creato dalla modifica viene cancellato e il valore che essa aveva terminato torna a essere quello
attuale. Una riga viene lasciata com'è se nel frattempo hai cambiato il valore a mano (lo hai modificato, rimosso, ripristinato o cancellato, oppure hai dato un altro valore
a una categoria a valore singolo). Il registro conserva le ultime 200 modifiche.

![Il registro delle modifiche automatiche](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Tornare a un punto precedente

Prima di ogni esecuzione che applica modifiche (un'esecuzione dalla scheda con o senza revisione, la lettura automatica delle nuove parti, i
comandi, un riordino) il tracker crea un **checkpoint**: l'intero stato dei suoi personaggi così come l'esecuzione lo ha trovato, con l'orologio
della storia e il punto fino a cui aveva letto (*Start of the book* prima della prima esecuzione). **Checkpoints**, nel pannello Processing, li
elenca, dal più recente: la parte fino a cui il tracker aveva letto, l'ora, che tipo di esecuzione è venuta dopo e quante modifiche ha applicato.
Sono elencati solo i checkpoint la cui parte si trova sul ramo attivo.

![Una modifica annullata](../../images/plugin-statetracker-reverted.png)

**Return to this point** su una riga annulla quell'esecuzione e tutto ciò che è venuto dopo: i valori dei personaggi (attuali e passati),
i riferimenti dell'orologio della storia, le parti elaborate e il registro delle modifiche automatiche tornano quelli del checkpoint, e l'esecuzione successiva
legge di nuovo le parti che seguono la sua parte, comprese quelle dell'esecuzione annullata. Ciò che il tracker aveva viene conservato come checkpoint
(*before a return to a checkpoint*), così puoi tornarci. Le tue impostazioni, il punto di partenza, le impostazioni dell'orologio e le categorie del libro restano
come sono ora (una categoria che hai cancellato nel frattempo ricompare quando i valori del checkpoint la usano). Prima chiede conferma, perché
viene annullato tutto ciò che è stato letto dopo il checkpoint, comprese le modifiche che hai fatto a mano da allora. Usalo quando una serie di esecuzioni è andata
storta, oppure dopo aver ripristinato un backup più vecchio del libro, se vuoi che il tracker si rimetta in pari da un punto di cui ti fidi.

Il tracker conserva gli ultimi 20 checkpoint di un libro, e sempre quello precedente all'ultima esecuzione, per quante richieste quell'esecuzione
abbia richiesto (un'esecuzione lunga crea un checkpoint prima di ciascuna delle sue richieste): quella riga dice *the latest run starts here*, così l'intera esecuzione
può essere annullata anche quando i suoi altri checkpoint hanno fatto uscire quelli più vecchi. Sono conservati tra i tuoi file (*Resources*, raggruppati per libro), non nel
libro, quindi i backup e le copie del libro non li includono.

<a id="tidying-the-state"></a>

### Riordinare lo stato

Alcuni stati svaniscono senza che la storia lo dica: un umore, i vestiti bagnati, il fiatone, una tazza tenuta in mano molto dopo il pasto.
**Tidy the state**, nel pannello Processing, interroga il modello su questi. Il modello legge le ultime parti elaborate insieme ai valori attuali
dei personaggi seguiti che compaiono in quelle parti, e per ogni valore può:

![La revisione di un riordino](../../images/plugin-statetracker-tidy-review.png)

- **eliminarlo**: non è più vero o non vale più la pena di conservarlo;
- **aggiornarlo**: le parti mostrano che si è evoluto (la rabbia è diventata sollievo);
- **unire** voci di un elenco che sono la stessa cosa (*corda* e *rotolo di corda*).

I valori che non nomina restano come sono, e così anche i valori bloccati. Ogni modifica è accompagnata da un motivo. Un valore scritto dal riordino (un aggiornamento o un'unione) è contrassegnato con *by the tidy* e con l'ultima parte letta, dato che la storia non lo ha dichiarato; modificandolo diventa tuo. Lo rivedi come qualsiasi
altra esecuzione (oppure viene applicato subito quando **Ask before applying** è disattivato). Un valore terminato dal riordino passa nella cronologia come
*tidied*, e **Reprocess from here** sull'ultima parte letta prima del riordino lo annulla. I personaggi che non compaiono nelle
ultime parti vengono lasciati stare, quindi una corda portata da qualcuno assente da venti capitoli resta.

Con **Tidy automatically** attivo (l'impostazione predefinita), il riordino parte anche da solo alla fine di un'esecuzione che applica le sue modifiche senza
chiedere, una volta che sono state lette **Tidy after this many parts** parti (10 per impostazione predefinita) dall'ultimo riordino. Un'esecuzione che rivedi non
avvia mai un riordino, così non ti viene imposta una seconda revisione.

Nelle impostazioni (l'ingranaggio):

- **Process new parts automatically**: quando una parte è definitiva, il modello la legge (al più tardi prima della generazione successiva).
  Con **Ask before applying** attivo, viene letta solo quando premi **Process now**: una revisione non ti viene mai imposta mentre
  stai scrivendo.
- **Ask before applying**: se disattivato, le modifiche vengono applicate subito e scritte nel registro (vedi sotto).
- **Parts per run**: quante parti legge una richiesta.
- **Tidy automatically** e **Tidy after this many parts**: vedi [Riordinare lo stato](#tidying-the-state). Il riordino legge inoltre
  lo stesso numero di ultime parti elaborate.
- **Lorebook for the model**: le voci attivate dalle parti (impostazione predefinita), l'intero lorebook, oppure nessuna.
- **Model for the extraction** e **Protocol for the extraction**: se vuoti, si usa il modello del libro.
- **Use these settings for new books** salva le impostazioni di questo libro (compresi il modello e il protocollo; i separatori
  restano con il libro) come quelle con cui parte un libro in cui lo State Tracker non è mai stato usato. **Forget the settings for new
  books** torna alle impostazioni integrate. I libri che usano già il tracker mantengono le proprie impostazioni.
<a id="prompts"></a>

## Prompt

Il messaggio di sistema della lettura (**Prompt di estrazione dello stato**) e quello del riordino (**Prompt di riordino dello stato**) sono
[impostazioni ereditate](../books/prompts.md#inherited-settings): un libro usa le proprie, altrimenti la cartella più vicina sopra di esso che ne imposta una,
altrimenti le tue, altrimenti il testo integrato nella lingua dei tuoi prompt (quello inglese è stato testato con un modello reale).

Impostali nella scheda *Prompt* del libro, sotto *Impostazioni delle estensioni*, nella finestra di dialogo di una cartella, o per tutti i tuoi libri in
*Impostazioni → Impostazioni delle estensioni → State Tracker* (se vuoto, mostra in grigio il testo integrato). Mantieni il formato di risposta JSON del
testo integrato: il plugin legge la risposta in base a quello. Le regole dell'[orologio della storia](#the-story-clock) vengono aggiunte dal plugin dopo
il prompt di estrazione quando il libro segue il tempo, quindi il tuo prompt non ne ha bisogno.

<a id="in-the-prompt"></a>

## Nel prompt

Il pulsante a forma di ingranaggio contiene le impostazioni del libro:

- **Nel prompt** inserisce lo stato dei personaggi seguiti presenti nella scena nel prompt di ogni generazione (l'ingranaggio diventa
  verde mentre è attivo).
- **Profondità** e **Ruolo** indicano dove va inserito, come per la Nota dell'autore: *Profondità* è il numero di messaggi che lo seguono (0 dopo le
  istruzioni del turno, 1 subito prima di esse).
- **Separatori dei nomi** indicano come viene diviso il campo *Present Characters* (per impostazione predefinita `,` `;` `/` `|` e le nuove righe). Le note tra
  parentesi vengono ignorate, quindi `Mara (asleep), Fiora` trova entrambi.

Il prompt riceve i personaggi della scena che hanno qualcosa da dire:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Puoi inserire lo stesso testo in qualsiasi punto di un modello con la macro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} (come argomento va bene qualsiasi elenco di nomi). La macro stampa lo
stato che **Nel prompt** sia attivo o no, quindi disattivalo quando usi la macro, altrimenti il modello riceve lo stato due volte.

<a id="commands"></a>

## Comandi

Per la barra dei comandi e per gli agenti:

| Comando | Che cosa fa |
|---|---|
| `state-status` | Le impostazioni, le categorie del libro e quelle tue di cui non ha una copia. |
| `list-state-characters` | I personaggi seguiti con le loro categorie. |
| `track-state-character` | Inizia a seguire un personaggio: nome, alias, categorie per nome. |
| `stop-tracking-state-character` | Smette di seguire un personaggio ed elimina il suo stato (prima chiede conferma). |
| `list-character-state` | I valori di un personaggio, attuali e passati, numerati. |
| `set-character-state` | Imposta un valore: personaggio, categoria, testo. |
| `remove-character-state` | Rimuove un valore in base al suo numero: passa nella cronologia. |
| `state-tracker-block` | Il testo del prompt per un elenco di personaggi (la macro). |
| `state-process` | Fa leggere al modello le parti successive e applica le modifiche; con `ask true` le restituisce invece numerate. |
| `apply-state-changes` | Applica le modifiche restituite da `state-process` o `state-tidy`, tutte o i numeri indicati. |
| `set-story-time` | Imposta a mano il tempo della storia dopo una parte elaborata (giorno, momento della giornata, data); se non ne indichi nessuno, rimuove il punto fisso. |
| `state-tidy` | Fa eliminare, aggiornare o unire al modello i valori sbiaditi; con `ask true` restituisce invece le modifiche numerate. |
| `state-reprocess` | Annulla quanto è stato letto da una parte e da quelle successive (prima chiede conferma). |
| `state-set-start` | Imposta la parte da cui inizia la lettura. |
