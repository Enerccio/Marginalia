---
label: State Tracker
order: 29
---

# State Tracker

Tiene traccia dello **stato** attuale dei tuoi personaggi: cosa indossano, cosa portano con sé, l'arma che hanno a portata di mano, le ferite,
l'umore o qualsiasi altra cosa tu voglia definire. Inserisce nel prompt lo stato dei personaggi presenti nella scena. Un modello dimentica
facilmente che la spada è andata perduta due capitoli fa o che il mantello è fradicio. Con State Tracker il prompt dice, per
ogni personaggio seguito che si trova nella scena, che cosa è vero di lui in questo momento.

!!!
Sei tu a scegliere chi viene seguito e che cosa viene registrato. Al modello vengono descritti solo i personaggi che aggiungi alla scheda,
e solo finché sono tra i *personaggi presenti* della parte che si sta scrivendo. Puoi aggiornare lo stato di persona, oppure lasciare che un
modello legga la storia e proponga le modifiche (vedi [Seguire la storia](#following-the-story)).
!!!

<a id="categories"></a>

## Categorie

Una **categoria** è una singola cosa che si può registrare su un personaggio. Ogni categoria ha:

- un **nome**, che è anche il modo in cui la chiama il prompt (*Wearing*, *Weapon at hand*, *Carrying*);
- un **tipo**:
  - **Single value**: un solo valore breve, e un nuovo valore sostituisce quello vecchio (l'arma a portata di mano, il luogo).
  - **List**: voci che si aggiungono e si rimuovono una alla volta (ciò che si porta con sé, le ferite).
  - **Description**: un unico testo che viene riscritto per intero (i vestiti, l'umore).
- un'**istruzione per il modello**: che cosa rientra nella categoria e che cosa no. Il modello la legge quando segue la
  storia.
- **Only what the text says**: se attiva, il valore cambia solo quando lo dice il testo; se disattivata, cambia anche per le conseguenze ovvie (bagnato
  dopo una nuotata).
- **Say "none" when empty**: quando il personaggio non ha un valore (un'arma perduta), il prompt dice *none* invece di tralasciare
  la categoria.

<a id="my-categories"></a>

### Le mie categorie

Le tue categorie si trovano in **Settings → Extension Settings → State Tracker**. I libri copiano le proprie categorie da queste. Finché
non le modifichi, ne hai cinque predefinite: *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* e *Mood*. Lì puoi aggiungere, modificare ed
eliminare le categorie, poi premi **Save** nella schermata Settings. **Reset to the built-in categories** ripristina le
cinque predefinite.

<a id="the-categories-of-a-book"></a>

### Le categorie di un libro

Un libro conserva una **copia propria** di ogni categoria che usa: così un backup o un'esportazione del libro contiene tutto, ed eliminare
una delle tue categorie non danneggia mai un libro. Il pulsante **Categories of this book** nella scheda State le elenca:

- **Add from my categories** copia nel libro una delle tue categorie.
- **New category for this book** crea una categoria che esiste solo in questo libro (il carico di una nave, una sintonia magica). Una categoria
  di questo genere è contrassegnata con *Only in this book*. **Save to my categories** la aggiunge alle tue categorie, così possono usarla anche altri libri.
- Una copia che non è più uguale alla tua categoria è contrassegnata con *Differs from your category*. **Update from my categories**
  adotta la tua versione. Nulla viene aggiornato senza il tuo intervento, perché un'istruzione modificata cambia il comportamento del modello.
- Modificando una categoria, la cambi solo in questo libro. Il suo tipo non può cambiare finché ci sono personaggi che hanno valori in quella categoria.
- Eliminando una categoria dal libro, elimini i valori che ogni personaggio ha in essa.

<a id="the-state-tab"></a>

## La scheda State

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) si arricchisce di una scheda **State**. Tutto viene salvato nel libro man mano che
lo modifichi.

![La scheda State con un personaggio seguito](../../images/plugin-statetracker.png)

![La cronologia di un valore](../../images/plugin-statetracker-history.png)

**Track a character** chiede un **nome**, facoltativamente degli **alias** (gli altri nomi con cui il personaggio è scritto nel
campo *Present Characters* di una parte, separati da virgole) e le **categorie da seguire**. L'elenco propone le categorie del
libro e le tue; se ne scegli una delle tue, viene copiata nel libro. Di un cavallo si possono seguire solo le *Injuries*, mentre della protagonista
si segue tutto.

**Import from the Character Tracker** (l'icona della persona accanto a **Track a character**) inizia a seguire i personaggi del
[Character Tracker](character-tracker.md) dello stesso libro. Elenca i personaggi che il libro non segue ancora (né come nome
né come alias) con le loro tagline, tutti spuntati; togli la spunta a quelli da escludere, controlla le **categorie da seguire** che riceverà
ogni personaggio importato (quelle del libro e le tue, come sopra) e premi **Import**. Vengono presi solo i nomi; a un personaggio puoi
assegnare altre categorie in seguito con la penna.

Ogni personaggio seguito ha un riquadro, inizialmente chiuso: aprilo con la freccia sul riquadro per vederne le categorie, ciascuna con
il valore o i valori attuali:

- **+** imposta il valore di una categoria a valore singolo o di descrizione (il valore attuale passa nella cronologia) oppure aggiunge una voce a un elenco.
- La penna modifica un valore, la croce lo **rimuove**: non è più vero, quindi passa nella cronologia e non viene inviato al modello.
- Il lucchetto contrassegna un valore come **bloccato** (una cicatrice, la spada di famiglia). Il [riordino](#tidying-the-state) non tocca i valori bloccati; la
  storia può comunque cambiarli.
- **History** mostra i valori passati della categoria con il motivo per cui sono decaduti (*replaced*, *removed* o *tidied*) e, quando è stato il modello
  a chiuderli, la parte in cui lo ha letto. **Restore** rende di nuovo attuale un valore
  passato (in una categoria a valore singolo o di descrizione, quello attuale passa nella cronologia al suo posto). Delete elimina un
  valore definitivamente.

La penna del personaggio ne modifica il nome, gli alias e le categorie. Togliendo la spunta a una categoria la nascondi, ma i suoi valori vengono conservati; spuntandola
di nuovo li recuperi. Il cestino smette di seguire il personaggio ed elimina tutto il suo stato.
<a id="following-the-story"></a>

## Seguire la storia

Il pannello **Processing** nella parte alta della scheda State permette a un modello di leggere la storia e capire che cosa è cambiato: un mantello inzuppato nel fiume, una lanterna passata a qualcun altro, una spada sguainata, una lettera persa. Legge le parti del ramo attivo in ordine, a partire dallo **Start point** (per impostazione predefinita l'inizio del libro; le parti precedenti non vengono mai lette), e ricorda fin dove è arrivato.

![Le impostazioni di elaborazione](../../images/plugin-statetracker-settings.png)

![La revisione delle modifiche proposte](../../images/plugin-statetracker-review.png)

- **Process now** legge le parti non ancora elaborate, **Process next part** solo la successiva. Per una serie lunga, prima ti viene chiesta conferma indicando quante richieste serviranno. Quando scorri l'elenco dei personaggi oltre questi pulsanti, **Process now**, **Process next part** e **Tidy the state** sono disponibili anche nella barra in cima alla scheda.
- Il modello riceve i personaggi monitorati presenti nelle parti, con le loro categorie, l'istruzione di ciascuna e i valori attuali, e risponde con le modifiche. Ogni modifica richiede una citazione dalla parte. Le modifiche che non sono compatibili (una categoria che il personaggio non monitora, un valore che ha già, una citazione da una parte che non esiste) vengono scartate.
- Un pannello mostra l'avanzamento e ciò che il modello scrive mentre lo scrive; nel frattempo puoi continuare a leggere e scrivere. Con **Ask before applying** attivo (impostazione predefinita) l'elaborazione ti aspetta: **Review changes** mostra le modifiche per personaggio, con il valore che termina barrato e il nuovo valore, che puoi correggere, e la citazione. Togli la spunta a ciò che è sbagliato e premi **Apply**; **Cancel** lascia tutto com'era, e le stesse parti verranno proposte di nuovo la volta successiva.
- Un valore letto dal modello mostra la parte da cui proviene. **Processed parts** elenca le parti che sono state lette; **Reprocess from here** annulla tutto ciò che è stato letto da quella parte e dalle successive (i valori che hai scritto o corretto restano) e le legge di nuovo. Fallo dopo aver riscritto una parte precedente. Una parte rigenerata, uno swipe o un altro ramo annullano da soli ciò che proveniva dalle parti che non ci sono più.

<a id="the-story-clock"></a>

### L'orologio della storia

Con **Story clock** attivo (nelle impostazioni, disattivato per impostazione predefinita) il modello segue anche il tempo della storia. Nella stessa richiesta dello stato, riferisce per ogni parte che cosa quella parte dice sul tempo: *la mattina dopo*, *tre giorni più tardi*, *quella notte*, *il quarantesimo giorno da quando ti sei svegliato*, *il venti di aprile*, un vago *le settimane si confusero l'una nell'altra* (segnato come approssimativo), oppure un flashback, un ricordo o un sogno del passato, che non fa avanzare l'orologio e non cambia nulla nello stato. Il modello non fa i conti: è il plugin a sommare i giorni.

![L'orologio della storia nelle impostazioni di elaborazione](../../images/plugin-statetracker-clock.png)

![Correggere a mano il tempo di una parte](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** indica l'evento da cui si contano i giorni (*il risveglio*): il tempo si legge *Giorno 14 dopo il risveglio, sera*. **Day at the start point**, **Time of day** e **Date at the start point** definiscono il tempo prima della prima parte letta; con una data, l'orologio conta anche le date (*20 aprile 1453*).
- Il pannello Processing mostra il **tempo della storia** in questo momento, e ogni parte elaborata mostra il tempo dopo di essa. Un giorno o una data dichiarati sostituiscono una stima precedente. Una parte che sposta soltanto il momento della giornata a uno precedente (dalla sera a *si svegliò alle prime luci*) porta l'orologio al giorno successivo.
- Il pulsante dell'orologio di una parte (o della riga del tempo della storia, per l'ultima parte) **imposta il tempo a mano**: un punto fisso (giorno, momento della giornata, data) che una nuova lettura della parte non sostituisce e da cui l'orologio continua a contare. **Remove the fixed point**, nella stessa finestra di dialogo, fa sì che torni a valere la lettura del modello.
- Nella revisione il tempo compare per primo, sotto **Story time**, con la citazione di ogni parte; togli la spunta a ciò che è sbagliato.
- Il blocco del prompt inizia con il tempo (*Story time: day 14 after the awakening, evening.*), anche quando nella scena non c'è nessun personaggio monitorato.
- Un valore ricorda il giorno della storia in cui è stato impostato (*giorno 4*). Il riordino vede quanto tempo è passato (*una tazza di tè, impostata 9 giorni fa*) ed elimina ciò che ha avuto il tempo di svanire.
- Con l'orologio attivo, ogni parte viene inviata al modello, anche quelle senza personaggi monitorati, perché qualsiasi parte può far avanzare il tempo.
- Una rielaborazione, una rigenerazione o un altro ramo annullano ciò che è stato letto dalle parti scomparse, come per lo stato; i punti fissi che hai impostato restano.

<a id="the-log-of-automatic-changes"></a>

### Il registro delle modifiche automatiche

Ciò che viene applicato senza revisione (un'elaborazione con **Ask before applying** disattivato, il riordino automatico, un comando senza `ask`) viene scritto in **Applied automatically** nel pannello Processing: chi, quale categoria, da quale parte (o *tidied*) e che cosa è cambiato (*+ lanterna*, *− corda*, *spada corta → ascia*). Nulla nel registro è modificabile, ma ogni riga ha un pulsante **Revert**. Funziona come se avessi tolto la spunta alla modifica nella revisione: il valore creato dalla modifica viene cancellato e il valore a cui aveva posto fine torna a essere quello attuale. Una riga viene lasciata com'è se nel frattempo hai cambiato il valore a mano (lo hai modificato, rimosso, ripristinato o cancellato, oppure hai dato un altro valore a una categoria a valore singolo). Il registro conserva le ultime 200 modifiche.

![Il registro delle modifiche automatiche](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Tornare a un punto precedente

Prima di ogni elaborazione che applica modifiche (un'elaborazione dalla scheda con o senza revisione, la lettura automatica delle nuove parti, i comandi, un riordino) il tracker crea un **checkpoint**: l'intero stato dei suoi personaggi così come l'elaborazione l'ha trovato, con l'orologio della storia e il punto fino a cui aveva letto (*Start of the book* prima della prima elaborazione). **Checkpoints** nel pannello Processing li elenca, dal più recente: la parte fino a cui il tracker aveva letto, il tempo, che tipo di elaborazione è venuta dopo e quante modifiche ha applicato. Sono elencati solo i checkpoint la cui parte si trova sul ramo attivo.

![Una modifica annullata](../../images/plugin-statetracker-reverted.png)

**Return to this point** su una riga annulla quell'elaborazione e tutto ciò che è venuto dopo: i valori dei personaggi (attuali e passati), i riferimenti dell'orologio della storia, le parti elaborate e il registro delle modifiche automatiche tornano quelli del checkpoint, e l'elaborazione successiva legge di nuovo le parti che seguono la sua parte, comprese quelle dell'elaborazione annullata. Ciò che il tracker aveva viene conservato come checkpoint (*before a return to a checkpoint*), così puoi tornarci. Le tue impostazioni, lo start point, le impostazioni dell'orologio e le categorie del libro restano come sono ora (una categoria che nel frattempo hai cancellato ritorna quando i valori del checkpoint la usano). Prima ti viene chiesta conferma, perché tutto ciò che è stato letto dopo il checkpoint viene annullato, comprese le modifiche che hai fatto a mano da allora. Usalo quando una serie di elaborazioni è andata storta, oppure dopo aver ripristinato un backup più vecchio del libro, se vuoi che il tracker si rimetta in pari da un punto di cui ti fidi.

Il tracker conserva gli ultimi 20 checkpoint di un libro, e sempre quello precedente all'ultima elaborazione, per quante richieste abbia richiesto (un'elaborazione lunga crea un checkpoint prima di ciascuna delle sue richieste): quella riga riporta *the latest run starts here*, così l'intera elaborazione può essere annullata anche quando gli altri suoi checkpoint hanno fatto uscire quelli più vecchi. Sono conservati tra i tuoi file (*Resources*, raggruppati per libro), non nel libro, quindi i backup e le copie del libro non li includono.

<a id="tidying-the-state"></a>

### Riordinare lo stato

Alcuni stati svaniscono senza che la storia lo dica: un umore, dei vestiti bagnati, il fiato corto, una tazza tenuta in mano molto dopo la fine del pasto. **Tidy the state** nel pannello Processing interroga il modello proprio su questi. Il modello legge le ultime parti elaborate insieme ai valori attuali dei personaggi monitorati presenti in quelle parti, e per ogni valore può:

![La revisione di un riordino](../../images/plugin-statetracker-tidy-review.png)

- **eliminarlo**: non è più vero o non vale più la pena conservarlo;
- **aggiornarlo**: le parti mostrano che si è evoluto (la rabbia si è trasformata in sollievo);
- **unire** le voci di un elenco che indicano la stessa cosa (*corda* e *rotolo di corda*).

I valori che non menziona restano come sono, e lo stesso vale per i valori bloccati. Ogni modifica è accompagnata da una motivazione. Un valore scritto dal riordino (un aggiornamento o un'unione) è contrassegnato con *by the tidy* e con l'ultima parte letta, dato che la storia non l'ha dichiarato; se lo modifichi, diventa tuo. Lo rivedi come qualsiasi altra elaborazione (oppure viene applicato subito quando **Ask before applying** è disattivato). Un valore a cui il riordino pone fine passa nella cronologia come *tidied*, e **Reprocess from here** sull'ultima parte letta prima del riordino lo annulla. I personaggi che non compaiono nelle ultime parti vengono lasciati stare, quindi una corda portata da qualcuno assente da venti capitoli resta dov'è.

Con **Tidy automatically** attivo (impostazione predefinita), il riordino parte anche da solo alla fine di un'elaborazione che applica le modifiche senza chiedere, una volta che dall'ultimo riordino sono state lette **Tidy after this many parts** parti (10 per impostazione predefinita). Un'elaborazione che rivedi tu non avvia mai un riordino, così non ti viene imposta una seconda revisione.

Nelle impostazioni (l'ingranaggio):

- **Process new parts automatically**: quando una parte è definitiva, il modello la legge (al più tardi prima della generazione successiva), come uno dei passaggi di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part), accanto al Knowledge Tracker. Con **Ask before applying** attivo, viene letta solo quando premi **Process now**: non ti viene mai imposta una revisione mentre stai scrivendo.
- **Ask before applying**: se disattivato, le modifiche vengono applicate subito e scritte nel registro (vedi sotto).
- **Parts per run**: quante parti legge una singola richiesta.
- **Tidy automatically** e **Tidy after this many parts**: vedi [Riordinare lo stato](#tidying-the-state). Il riordino legge anche altrettante tra le ultime parti elaborate.
- **Lorebook for the model**: le voci attivate dalle parti (predefinito), l'intero lorebook oppure nessuna.
- **Model for the extraction** e **Protocol for the extraction**: se vuoti, si usa il modello del libro.
- **Use these settings for new books** salva le impostazioni di questo libro (compresi il modello e il protocollo; i separatori restano nel libro) come quelle con cui parte un libro in cui lo State Tracker non è mai stato usato. **Forget the settings for new books** torna alle impostazioni integrate. I libri che usano già il tracker mantengono le proprie impostazioni.
<a id="prompts"></a>

## Prompt

Il messaggio di sistema della lettura (**State extraction prompt**) e quello del riordino (**State tidy prompt**) sono [impostazioni ereditate](../books/prompts.md#inherited-settings): un libro usa le proprie, altrimenti quelle della cartella più vicina sopra di esso che ne imposta una, altrimenti le tue, altrimenti il testo integrato nella tua lingua dei prompt (quello inglese è stato provato con un modello reale).

Impostali nella scheda *Prompts* del libro, sotto *Extension Settings*, nella finestra di dialogo di una cartella, oppure per tutti i tuoi libri in *Settings → Extension Settings → State Tracker* (se il campo è vuoto, il testo integrato appare in grigio). Mantieni il formato di risposta JSON del testo integrato: il plugin legge la risposta in base a quello. Le regole dell'[orologio della storia](#the-story-clock) vengono aggiunte dal plugin dopo il prompt di estrazione quando il libro segue il tempo, quindi il tuo prompt non ha bisogno di includerle.

<a id="in-the-prompt"></a>

## Nel prompt

Il pulsante con l'ingranaggio contiene le impostazioni del libro:

- **In prompt** inserisce nel prompt di ogni generazione lo stato dei personaggi monitorati presenti nella scena (l'ingranaggio diventa verde finché è attivo).
- **Depth** e **Role** indicano dove va inserito, come per la Nota dell'autore: *Depth* è il numero di messaggi che lo seguono (0 dopo le istruzioni del turno, 1 subito prima di esse).
- **Name separators** indica come viene suddiviso il campo *Present Characters* (per impostazione predefinita `,` `;` `/` `|` e le interruzioni di riga). Le note tra parentesi vengono ignorate, quindi `Mara (asleep), Fiora` li trova entrambi.

Nel prompt finiscono i personaggi della scena che hanno qualcosa da dire:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Puoi inserire lo stesso testo in qualsiasi punto di un modello con la macro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} (come argomento va bene qualsiasi elenco di nomi). La macro stampa lo stato indipendentemente dal fatto che **In prompt** sia attivo, quindi disattivalo quando usi la macro, altrimenti il modello riceve lo stato due volte.

<a id="commands"></a>

## Comandi

Per la barra dei comandi e per gli agenti:

| Comando | Cosa fa |
|---|---|
| `state-status` | Le impostazioni, le categorie del libro e quelle tue di cui il libro non ha una copia. |
| `list-state-characters` | I personaggi monitorati con le loro categorie. |
| `track-state-character` | Inizia a monitorare un personaggio: nome, alias, categorie indicate per nome. |
| `stop-tracking-state-character` | Smette di monitorare un personaggio ed elimina il suo stato (prima chiede conferma). |
| `list-character-state` | I valori di un personaggio, attuali e passati, numerati. |
| `set-character-state` | Imposta un valore: personaggio, categoria, testo. |
| `remove-character-state` | Rimuove un valore in base al suo numero: finisce nella cronologia. |
| `state-tracker-block` | Il testo del prompt per un elenco di personaggi (la macro). |
| `state-process` | Fa leggere al modello le parti successive e applica le modifiche; con `ask true` le restituisce invece numerate. |
| `apply-state-changes` | Applica le modifiche restituite da `state-process` o `state-tidy`, tutte oppure i numeri indicati. |
| `set-story-time` | Imposta a mano il tempo della storia dopo una parte elaborata (giorno, momento della giornata, data); se non ne indichi nessuno, rimuove il punto fisso. |
| `state-tidy` | Fa eliminare, aggiornare o unire al modello i valori ormai sbiaditi; con `ask true` restituisce invece le modifiche numerate. |
| `state-reprocess` | Annulla ciò che è stato letto da una parte e da quelle successive (prima chiede conferma). |
| `state-set-start` | Imposta la parte da cui inizia la lettura. |
