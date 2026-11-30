---
label: Knowledge Tracker
order: 11
---

# Knowledge Tracker

Tiene traccia di ciò che i personaggi della tua storia sanno, e di ciò che **non** sanno, e lo inserisce nel prompt. Un modello
tende a far sapere a un personaggio cose su persone che non ha mai incontrato (il nome, il lavoro, il volto), a meno che le
istruzioni non lo impediscano; con il Knowledge Tracker il prompt dice, per ogni personaggio seguito presente nella scena,
che cosa quel personaggio sa e che non sa nient'altro.

!!!
Sei tu a scegliere chi viene seguito. Al modello vengono descritti solo i personaggi che aggiungi alla scheda, e solo finché sono
tra i *present characters* della parte che si sta scrivendo. Nulla viene dedotto dal testo della storia.
!!!

<a id="the-knowledge-tab"></a>

## La scheda Knowledge

Nella barra laterale sinistra dell'[editor della storia](../books/story-editor.md) compare una scheda **Knowledge** accanto a *Outline*. Tutto viene salvato nel libro man mano che lo modifichi.

![La scheda Knowledge](../../images/plugin-knowledgetracker.png)

**Track a character** chiede un **nome** e, facoltativamente, degli **alias**: gli altri nomi con cui il personaggio è scritto nel
campo *Present Characters* di una parte, separati da virgole. Un nome o un alias può appartenere a un solo personaggio seguito.

**Import from the Character Tracker** (l'icona della persona accanto a **Track a character**) inizia a seguire i personaggi del
[Character Tracker](character-tracker.md) dello stesso libro. Elenca i personaggi che il libro non segue ancora (né come nome
né come alias) con le loro tagline, tutti spuntati; togli la spunta a quelli da escludere e premi **Import**. Vengono presi solo i
nomi: la tagline e la nota descrivono un personaggio, non sono qualcosa che lui sa. Con **Their relationships count as
meetings** un personaggio importato ha già incontrato le persone con cui è in relazione nel Character Tracker (vengono scritte nel
suo elenco **Has met** come se le avessi scritte tu, quindi l'elaborazione le conserva).

**Who has met whom** (l'icona della stretta di mano, accanto all'importazione) imposta in una volta sola gli incontri tra i personaggi seguiti, senza
scrivere nomi. Scegli un personaggio a sinistra; a destra ogni altro personaggio seguito ha una casella di controllo, spuntata quando il
personaggio scelto lo ha incontrato. Metti la spunta per aggiungere l'incontro, toglila per rimuoverlo; ogni modifica viene salvata subito e le schede dei personaggi la mostrano
quando chiudi la finestra. Un incontro vale in un solo senso: spuntare Thomas per Fiora non spunta Fiora per Thomas, a meno che non sia spuntato **Mutual**: in quel caso ogni spunta
aggiunta o tolta vale subito per entrambi, il che è più rapido quando i due si conoscono già (si applica alle modifiche che
fai mentre è spuntato, non agli incontri già impostati). Un incontro spuntato
conta come tuo (l'elaborazione lo conserva); uno a cui togli la spunta ma che la storia mostra ritorna se quella parte viene riletta. Servono
almeno due personaggi seguiti.

Apri un personaggio con la freccia sulla sua scheda per vedere che cosa sa:

| | |
|---|---|
| **Knows** (verde) / **Does not know** (rosso) | Una breve frase su qualsiasi cosa: una persona, un luogo, un segreto, un evento (*Peter sa del complotto contro il duca*, *Fiora non sa che Thomas è suo padre*). Scrivi esplicitamente ciò che un personaggio **non** sa: è questo che il modello rispetta. |
| L'ordine e **#12** | Le conoscenze più recenti sono in cima (anche tra le *old knowledge*). Una voce appresa dal modello termina con il numerino della parte in cui è stata appresa (**#12**): un clic fa scorrere la storia fino a quella parte e la fa lampeggiare (su un telefono chiude prima il pannello laterale). Le voci scritte da te non hanno numero, e non ce l'ha nemmeno una la cui parte non si trova sul ramo attivo (un altro ramo, oppure la parte è stata eliminata). |
| **Add knowledge** | Aggiunge una voce, subito attiva. Limitala a **un solo concetto**: una voce che dice due cose (*non sa chi sia Thomas, non lo ha mai incontrato*) viene ritirata non appena una delle due smette di essere vera. Il pulsante **edit** cambia il testo e il tipo. |
| **Retract** (il cerchio barrato) | La voce non è più vera (*non ha mai incontrato Thomas* dopo che si sono incontrati). Non viene eliminata: diventa *old knowledge* e non viene più inviata al modello. |
| **Lock** (il lucchetto, sulle voci apprese dal modello) | Il [passaggio di riordino](#tidying-the-knowledge) non vede mai una voce bloccata: usalo per ciò che deve restare, un tradimento, un segreto. La storia può comunque contraddire una voce bloccata (un personaggio che perde la memoria): la lettura della storia la ritira come di consueto. |
| **Delete** | Rimuove definitivamente una voce, dopo una richiesta di conferma. Retract la conserva, quindi usa quello in caso di dubbio. |
| **Select items** (accanto a **Add knowledge**) | Per eliminare rapidamente molte voci: ogni voce del personaggio, comprese quelle vecchie, riceve una casella di controllo. **Select all** / **Deselect all** le spunta o le deseleziona tutte, **Delete selected (n)** rimuove definitivamente quelle spuntate dopo un'unica richiesta di conferma, **Cancel** esce dalla selezione. |
| **Has met** | Le persone che il personaggio ha incontrato, annotate dall'[elaborazione](#processing). L'elaborazione può annotare un nome che non è una persona (un appunto nel campo dei personaggi presenti): apri **Edit** e modifica l'elenco **Has met**, un nome dopo l'altro separati da virgole. I nomi che scrivi restano quando la storia viene riletta; uno che rimuovi ritorna solo se viene riletta la parte in cui è stato visto. |
| **Old knowledge (n)** | Chiusa per impostazione predefinita. Ogni voce vecchia dice perché lo è: *retracted* (con il numero della parte la cui lettura l'ha ritirata, quando è stato il modello), *declined* in una revisione, oppure *tidied*. Può essere **copiata**, **modificata**, **ripristinata** (torna attiva, da quel momento in poi) o eliminata. |

<a id="mass-changes"></a>

### Modifiche di massa

Il pulsante **Mass changes** (l'icona dell'elenco accanto a **Track a character**) apre una finestra con tutti i personaggi seguiti e
tutte le loro voci, anche quelle vecchie, in una griglia con caselle di controllo: il tipo, il testo, lo stato (*Active*, oppure vecchia: *retracted*,
*declined in a review*, *tidied*), la provenienza (*Initial state*, *Written by hand*, *Learned from the story*) e
la parte in cui è stata appresa. Spunta le voci in tutte le griglie che vuoi (la casella nell'intestazione di una griglia spunta tutte le sue voci,
**Select all** / **Deselect all** nella barra in basso tutte le voci di tutti i personaggi), poi:

| | |
|---|---|
| **Retract selected (n)** | Le voci attive spuntate diventano *old knowledge*, come fa **Retract** per una sola. |
| **Restore selected (n)** | Le voci vecchie spuntate tornano attive, da quel momento in poi. |
| **Delete selected (n)** | Rimuove definitivamente le voci spuntate, dopo un'unica richiesta di conferma. |
| **Copy selected (n)** | Copia le voci spuntate, di tutti i personaggi, per incollarle in un altro personaggio. |
| **Paste (n)** (nell'intestazione di ogni personaggio) | Aggiunge le voci copiate a quel personaggio. Una voce incollata conta come scritta da te (una iniziale resta iniziale) e mantiene il tipo, il blocco e l'eventuale condizione di voce vecchia; quelle che il personaggio ha già (stesso tipo e stesso testo) vengono saltate. Le voci copiate restano fino alla copia successiva, anche dopo la chiusura della finestra, quindi si possono incollare in più personaggi. |

I conteggi sui pulsanti dicono quante delle voci spuntate vengono modificate da ciascuno. Le spunte restano dopo una modifica, così le voci
ritirate possono poi essere eliminate.

**Export to JSON** (in cima alla finestra) scarica come file i personaggi seguiti del libro (nomi, alias, voci con il loro
tipo, stato, origine e blocco, le persone che hanno incontrato); non include nulla dell'elaborazione, quindi si adatta a qualsiasi libro.
**Import from JSON** legge un file di questo tipo nel libro e si limita ad aggiungere: un personaggio il cui nome è già seguito dal libro (come
nome o come alias) riceve gli alias, le voci e le persone incontrate che non ha ancora (una voce con lo stesso tipo e lo stesso testo viene
saltata), gli altri diventano nuovi personaggi seguiti; un alias che appartiene già a un altro personaggio viene tralasciato. Una voce importata
non ha alle spalle alcuna parte di questo libro, quindi una rielaborazione non la scarta mai: una appresa dal modello conta come scritta da te, una
vecchia resta vecchia. Il messaggio dopo l'importazione dice quanti personaggi sono stati aggiunti o aggiornati e quante voci sono state aggiunte
o erano già presenti.
<a id="what-goes-into-the-prompt"></a>

## Cosa finisce nel prompt

Per ogni personaggio seguito che si trova tra i personaggi presenti, il prompt riceve un blocco come questo:

```
What the characters of this scene know. A character acts only on the knowledge listed for it:

Fiora knows: Mara, a courier of the Guild of Lamps and the sister of her friend Nell; she owes the Guild of Lamps forty crowns.
Fiora does not know: that her father is alive, or that Thomas is her father.
Fiora has met: Mara.
Fiora is currently with: Mara, Thomas.
Fiora has never met or heard of anyone else in this story and knows nothing else of its secrets, plans or events.
```

Vengono inviati solo gli elementi attivi. L'ultima riga (la riga del **mondo chiuso**) è ciò che impedisce al modello di attribuire al personaggio
conoscenze che non può avere; riguarda ciò che la storia racconta (persone, luoghi, segreti, piani, eventi), non ciò che una persona di quel
mondo sa comunque, quindi un personaggio continua a conoscere la propria città. Puoi disattivare la riga nelle impostazioni. Un personaggio
seguito che non è presente non riceve nulla, nemmeno una riga che dica che non sa.

<a id="who-is-present"></a>

### Chi è presente

Il blocco viene creato a partire dal campo **Present Characters** della parte. Il campo è testo libero, perciò viene letto con una certa tolleranza:

- il testo tra parentesi viene ignorato: `Tomáš (tired), Mizuki` corrisponde a Tomáš e Mizuki;
- i nomi vengono divisi in corrispondenza dei **separatori** (predefiniti: `,` `;` un a capo, `/`, `|`, `、` `，` `；`);
- ciò che segue ` - ` o `:` è una nota e viene scartato (`Mara - wounded`);
- maiuscole e minuscole, accenti e un *the* iniziale non contano;
- un nome deve corrispondere **per intero**: *il fratello di Mara* non è *Mara*. Usa gli alias quando un personaggio viene scritto in più
  di un modo. Il motivo è che una corrispondenza mancata costa un blocco, mentre una corrispondenza errata descriverebbe un personaggio che
  non è nella scena.

Il campo *Point of View* non viene letto a parte, quindi scrivi anche il personaggio del punto di vista tra i personaggi presenti.

<a id="processing"></a>

## Elaborazione

Il plugin segue la storia. L'**elaborazione** legge in ordine le parti del ramo attivo, dal **punto di partenza** in poi, e
mantiene un **cursore** (l'ultima parte che ha letto). Senza il modello annota chi ha incontrato chi: un personaggio seguito ha incontrato ogni nome
che compare insieme a lui nel campo dei personaggi presenti, e il blocco li elenca. Con il modello trova anche ciò che i personaggi
hanno **appreso** (vedi [Leggere ciò che i personaggi apprendono](#reading-what-the-characters-learn)).

![Il pannello di elaborazione](../../images/plugin-knowledgetracker-processing.png)

Il pannello in cima alla scheda mostra a che punto è l'elaborazione. Si ricarica da solo quando una nuova parte è definitiva (dopo
l'annotazione e la riscrittura automatiche, se il libro le prevede); se aggiungi, modifichi o elimini parti in altro modo, premi il pulsante **Refresh**
(le frecce accanto all'ingranaggio) per rileggere la storia. Contiene:

- **Process now**: legge le parti non ancora elaborate.
- **Process next part**: legge solo la prima parte non ancora elaborata, un passo alla volta (con il modello: una sola richiesta per quella parte, qualunque sia il valore di *Parts per run*). Usalo per provare le impostazioni o per vedere cosa trova il modello in una singola parte. Il comando `knowledge-process` con `parts` impostato a 1 fa la stessa cosa.
- **Start point**: la parte da cui inizia l'elaborazione (*Start of the book* per impostazione predefinita). Le parti precedenti non vengono mai lette. Spostandolo
  indietro, le parti vengono rilette dal nuovo inizio; spostandolo avanti, ciò che è già stato letto rimane.
- **Processed parts**: le ultime parti lette. Una parte il cui testo è **cambiato da quando è stata elaborata** (l'hai modificata o
  riscritta) viene contrassegnata; nulla viene rielaborato automaticamente per questo. Il pulsante di una riga, **Reprocess from here**,
  ritira ciò che proveniva da quella parte e dalle successive (gli elementi e le ritrattazioni che hai scritto a mano restano) e le legge di nuovo.

Quando scorri l'elenco dei personaggi oltre questi pulsanti, **Process now**, **Process next part** e **Tidy knowledge**
sono disponibili anche nella barra in cima alla scheda, così puoi avviare l'elaborazione senza tornare su.

Cosa fa il plugin da solo, quando **Process new parts automatically** è attivo (è disattivato per impostazione predefinita):

- Prima dell'avvio di una generazione, vengono elaborate le parti scritte dall'ultima volta, così il prompt sa chi ha incontrato chi. Una parte
  che sta per essere sostituita da un *Regenerate* o da uno swipe viene lasciata stare. Con il modello, la lettura tramite il modello avviene solo quando
  **Ask before applying** è disattivato (vedi sotto); altrimenti si annota soltanto chi ha incontrato chi, e la ricerca da parte del modello va avviata
  dalla scheda, perché una revisione non ti viene mai imposta nel bel mezzo di una generazione.
- Quando una parte viene **rigenerata** e arriva il nuovo testo, ciò che era stato appreso dal vecchio testo viene ritirato.
- Quando fai uno **swipe** o passi a un altro ramo, il cursore torna all'ultima parte che i due rami hanno in comune.
<a id="reading-what-the-characters-learn"></a>

## Leggere ciò che i personaggi apprendono

Nelle impostazioni, spunta **Read what the characters learn with the model**. A quel punto **Process now** chiede al modello, per le
parti successive della storia, che cosa ha **appreso** ogni personaggio monitorato che vi compare: ciò che ha visto, sentito, letto o che gli è stato detto. Il modello
indica anche quali voci la storia **contraddice** (*non ha mai incontrato Thomas* dopo che i due si sono incontrati). La richiesta contiene le parti (con il loro
punto di vista e i personaggi presenti), ciò che ogni personaggio monitorato sa ora e, a tua scelta, il lorebook; al modello
viene detto di tralasciare ciò che una persona di quel mondo sa comunque (chi è il re) e ciò che deriva dal personaggio stesso
(una succube sa di avere la coda), e di non riferire nulla di cui non sia sicuro. Un personaggio monitorato che non è presente in
nessuna delle parti non viene preso in considerazione.

Ogni esecuzione è una richiesta al modello. Quando a **Process now** ne servirebbero più di tre (un lungo tratto di storia
non ancora elaborato, oppure **Parts per run** impostato su un valore basso), prima ti dice di quante parti e richieste si tratta e
all'incirca quanto testo passa per il modello, e parte solo quando confermi. Ogni richiesta porta con sé anche le
istruzioni, il lorebook e le conoscenze dei personaggi, quindi il costo reale è più alto di quello del solo testo.

Quando **Ask before applying** è disattivato, le modifiche vengono applicate subito e ognuna viene scritta nel registro **Applied
automatically**, nella sezione Processing della scheda: chi ha acquisito o perso che cosa, e a partire da quale parte. Nulla nel registro è
modificabile, ma ogni riga ha un pulsante **Revert**: una voce aggiunta viene rifiutata (resta sotto *Old knowledge*, come succede a
un'aggiunta rifiutata nella revisione), una voce ritirata torna attiva. Una riga la cui voce hai nel frattempo modificato, eliminato o ritirato
a mano viene lasciata com'è. Il registro conserva le ultime 200 modifiche.

<a id="returning-to-an-earlier-point"></a>

### Tornare a un punto precedente

Prima di ogni esecuzione che cambia le conoscenze (un'esecuzione dalla scheda con o senza revisione, la lettura automatica delle nuove parti, i
comandi `knowledge-process` e `knowledge-tidy`, un riordino e una lettura senza il modello) il tracker crea un **checkpoint**: lo
stato completo dei suoi personaggi così come l'esecuzione l'ha trovato, con il punto fino a cui era arrivato a leggere (*Start of the book* prima della prima esecuzione).
**Checkpoints**, nel pannello Processing, li elenca a partire dal più recente: la parte fino a cui il tracker aveva letto, l'ora, il tipo di esecuzione
che è venuta dopo e quanto ha aggiunto e ritirato. Sono elencati solo i checkpoint la cui parte si trova sul ramo attivo.

**Return to this point**, su una riga, annulla quell'esecuzione e tutto ciò che è venuto dopo: i personaggi e le loro conoscenze, le parti
elaborate e il registro delle modifiche automatiche sono quelli del checkpoint, e l'esecuzione successiva rilegge le parti che seguono la sua parte, comprese
quelle dell'esecuzione annullata. Le tue impostazioni e il punto di partenza restano quelli attuali. Prima chiede conferma, perché tutto ciò che è stato appreso
dopo il checkpoint viene annullato, comprese le modifiche che hai fatto a mano da allora; ciò che il tracker aveva viene conservato come checkpoint
(*before a return to a checkpoint*), così puoi tornarci. Usalo quando un'esecuzione o una serie di esecuzioni è andata storta, oppure dopo aver
ripristinato un backup più vecchio del libro, se vuoi che il tracker si rimetta in pari partendo da un punto di cui ti fidi.

Il tracker conserva gli ultimi 20 checkpoint di un libro, e sempre quello che precede l'esecuzione più recente, per quante richieste quell'esecuzione
abbia richiesto (un'esecuzione lunga crea un checkpoint prima di ciascuna delle sue richieste): quella riga riporta *the latest run starts here*, così l'intera esecuzione
può essere annullata anche quando i suoi altri checkpoint hanno spinto fuori quelli più vecchi. I checkpoint sono conservati tra i tuoi file (*Resources*, raggruppati per libro), non nel
libro, quindi i backup e le copie del libro non li includono.

Con **Ask before applying** disattivato, la nuova parte viene letta non appena è definitiva: quando la generazione è terminata oppure, se per il
libro sono attive l'annotazione automatica (e la riscrittura) o una traduzione, quando queste sono concluse, così il modello legge il testo che tieni e lavora
mentre tu lo leggi. È uno dei passaggi di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part). La generazione successiva trova quindi le conoscenze aggiornate e non deve aspettare. Ciò che rimane (un'esecuzione che hai
interrotto, una finestra che hai chiuso) viene letto prima della generazione successiva, come in precedenza.

Mentre il modello lavora, un piccolo **pannello di avanzamento** resta sospeso sopra la pagina. **Non è modale**: puoi continuare a leggere e
modificare la storia, e puoi **trascinarlo** prendendolo dal titolo. Chiudendolo lo nascondi, ma il lavoro continua (**Cancel** lo interrompe).

![Il pannello di avanzamento](../../images/plugin-knowledgetracker-progress.png)

Mentre il modello risponde, il pannello mostra **What the model is writing** man mano che il testo arriva: prima il suo ragionamento e poi la risposta, così una
lunga attesa con un modello lento non si riduce a una barra vuota. Quando la richiesta è conclusa, lo stesso testo resta sotto **What the model thought** (un
blocco per ogni richiesta dell'esecuzione, con ciò che ha risposto), anche quando non ha proposto **nulla** e non si apre alcuna revisione: la scheda mantiene un
pulsante **Last run: what the model thought** che riapre il pannello, così puoi capire perché non è stato aggiunto niente.

Quando il modello ha risposto, il pannello lo segnala e mostra **Review changes**; lo stesso pulsante si trova nel pannello di elaborazione
della scheda (*3 changes to review*). **La revisione non si apre mai da sola.** È una tabella delle modifiche, raggruppate per
personaggio:

![La revisione delle modifiche](../../images/plugin-knowledgetracker-review.png)

Sotto la tabella, **What the model thought** (inizialmente chiuso) contiene il ragionamento che il modello ha fatto prima di rispondere, quando il modello
lo invia: mostra perché una modifica è stata proposta, o perché ne manca una che ti aspettavi, così puoi valutare la modifica prima di applicarla. Con un modello che
non ragiona, lì non compare nulla.

| | |
|---|---|
| La casella di spunta | Indica se la modifica viene applicata. All'inizio sono tutte spuntate; ogni personaggio ha **Check all** / **Uncheck all**. |
| **Retract** / **Add** | Un ritiro rende vecchia una voce (viene conservata, vedi [la scheda](#the-knowledge-tab)). Un'aggiunta è una nuova voce, *Knows* o *Does not know*. Il testo e il tipo di un'aggiunta si possono **modificare** prima di applicarla. |
| La citazione | Le parole della parte che lo dimostrano, e di quale parte si tratta. Una citazione che non si trova in quella parte viene segnalata: il modello potrebbe essersela inventata, controllala prima di accettare. |

**Apply** applica le modifiche spuntate e passa oltre. **Cancel** interrompe l'intera serie e non cambia nulla: le stesse parti vengono
riproposte la volta successiva. Un'aggiunta da cui togli la spunta viene **conservata come conoscenza vecchia** con la sua citazione (puoi ripristinarla);
un ritiro senza spunta lascia la voce com'è. Ciò che il modello ha detto e che non è stato possibile usare (un personaggio su cui non gli era stato
chiesto nulla, una voce che non esiste, una modifica senza citazione, qualcosa che il personaggio sa già) è elencato sotto *Left out*.
Ciò che è stato applicato porta con sé la sua parte, quindi **Reprocess from here** lo annulla di nuovo. Se la storia è cambiata mentre
stavi facendo la revisione (un altro ramo, una parte eliminata), le modifiche non vengono applicate e devi rielaborare.

Le parti vengono lette in **esecuzioni** di **Parts per run** parti (1 per impostazione predefinita); una parte che non sta nel contesto del modello viene
accorciata a quanto ci sta. Una serie prosegue, esecuzione dopo esecuzione, fino all'ultima parte ormai assestata; in una serie che chiede conferma, un'esecuzione in cui
il modello non ha trovato nulla viene saltata senza chiedere. Con **Ask before applying** disattivato, le modifiche vengono applicate subito e il
pannello tiene un registro con una riga per ogni esecuzione.

!!!
Il prompt è stato provato con un modello su poche scene, non in modo esteso: impedisce ai personaggi di apprendere ciò che non hanno
percepito, ma controlla quello che viene proposto, soprattutto per i personaggi che sono in una scena lunga. La richiesta viene inviata al modello
che scegli qui sotto, con i consueti costi e le consuete condizioni di privacy di quel servizio.
!!!
<a id="tidying-the-knowledge"></a>

## Riordinare le conoscenze

Il modello annota ciò che ogni personaggio impara e, in una storia lunga, l'elenco cresce, con più cose di poco conto di quante
se ne vogliano inviare al modello a ogni richiesta. **Tidy knowledge** (accanto a **Process now**, richiede l'impostazione del modello) chiede al modello di
rileggere ciò che un personaggio sa, con le ultime parti elaborate della storia come contesto, e di

- **scartare** un elemento che non vale la pena conservare: curiosità, un dettaglio di una scena che tutti i presenti hanno visto (è la storia a conservarlo), qualcosa
  che gli eventi successivi hanno superato, qualcosa che dice la stessa cosa di un altro elemento;
- **unire** più elementi sullo stesso argomento in uno solo che conservi ogni fatto.

Un elemento scartato o unito non viene eliminato: diventa *Old knowledge* e si può ripristinare. Le modifiche vengono sottoposte a revisione, come quelle di
una lettura (lo decide **Ask before applying**), oppure applicate subito e scritte nel log con un pulsante **Revert**.

Il riordino può toccare solo ciò che il modello ha imparato e che tu non hai **bloccato**. Gli elementi iniziali, quelli che hai aggiunto o modificato
a mano, quelli bloccati e quelli vecchi non vengono mai cambiati (i primi due tipi e quelli bloccati vengono mostrati al modello perché
possa vedere di che cosa un elemento sarebbe il doppione). Un segreto che nessuna parte menziona da molto tempo non è un motivo per scartarlo, e il
prompt lo dice; quando è in dubbio, il modello tiene l'elemento. Un personaggio con meno di **Tidy: from this many items** (8) elementi
imparati dal modello non viene riordinato, e **Tidy: parts of context** (10) è il numero delle ultime parti elaborate che il modello legge.

**Tidy automatically** (un'impostazione, disattivata per impostazione predefinita) esegue il riordino da solo alla fine di un'esecuzione le cui modifiche vengono applicate senza
chiedere (**Ask before applying** disattivata, quindi anche la lettura automatica delle nuove parti), una volta che il modello ha letto **Tidy after this many
parts** (10) parti dall'ultimo riordino. Ciò che cambia viene applicato e scritto nel log con un pulsante **Revert**, e il log dell'esecuzione
lo segnala. Un'esecuzione che passa dalla tua revisione non avvia mai un riordino da sola, e un personaggio con troppo pochi elementi viene saltato senza interpellare il modello.

Lo stesso dalla barra dei comandi: `knowledge-tidy` (`ask true` per ottenere le modifiche come elenco; la scheda aperta mostra poi il pulsante
di revisione), e `lock-knowledge` / `unlock-knowledge` con il personaggio e il numero dell'elemento.

<a id="settings"></a>

## Impostazioni

L'ingranaggio accanto a *Track a character*:

| Impostazione | |
|---|---|
| **In prompt** | Inserisce il blocco nel prompt di ogni generazione. Il pulsante diventa verde quando è attivo. |
| **Depth** | Dove va inserito, contando in messaggi dalla fine del prompt: `0` dopo le istruzioni del turno, `1` subito prima. Non va mai prima del prompt di sistema. |
| **Role** | Se viene inviato come messaggio *System*, *Assistant* o *User*. |
| **Say that nothing else is known** | La riga del mondo chiuso. |
| **Give what the characters know to the annotation** | Attiva (predefinita): [Annota con l'IA](#annotating-with-what-the-characters-know) riceve ciò che i personaggi tracciati della parte sapevano quando questa inizia. |
| **Process new parts automatically** | Vedi [Elaborazione](#processing). |
| **Read what the characters learn with the model** | L'elaborazione chiede al modello che cosa ha imparato ogni personaggio tracciato e lo propone. Disattivata (predefinita): l'elaborazione annota soltanto chi ha incontrato chi, il che non costa nulla. |
| **Ask before applying** | Attiva (predefinita): ogni proposta viene mostrata per la revisione. Disattivata: viene applicata subito e registrata nel log. |
| **Let the model read earlier parts** | Mentre legge le nuove parti, il modello può leggere la parte in cui un elemento è stato appreso (gli elementi dicono "learned in part 12"), per vedere se ciò che legge lo conferma, lo ripete o lo contraddice: per esempio, una voce sentita dire che ora viene vista con i propri occhi. Al massimo 5 letture di una parte ciascuna per richiesta, il testo di una parte lunga viene tagliato a ciò che entra nel contesto, e la revisione mostra quali parti ha letto. Ogni lettura è un giro in più verso il modello, perciò è disattivata per impostazione predefinita. Un modello che non può chiamare funzioni legge la richiesta come prima. |
| **Parts per run** | Quante parti legge una richiesta. Un numero più grande costa meno, ma dà una risposta più lunga e una revisione più impegnativa. |
| **Tidy automatically**, **Tidy after this many parts** | Il riordino parte da solo alla fine di un'esecuzione che applica le modifiche senza chiedere, ogni questo numero di parti (10). Disattivato per impostazione predefinita. |
| **Tidy: parts of context** | Quante delle ultime parti elaborate legge il riordino (10). |
| **Tidy: from this many items** | Un personaggio con meno elementi imparati dal modello (e non bloccati) non viene riordinato (8). |
| **Lorebook for the model** | *Entries the parts activate* (predefinita: le voci che una generazione userebbe per queste parti), *The whole lorebook* (tutte le voci; quando non entra nel contesto, vengono inviate quelle attivate e la nota lo segnala) oppure *No lorebook*. |
| **Model / Protocol for the extraction** | Vuoto: il modello del libro. Per questo basta un modello più economico, e su un server che conserva una sola cache dei prompt un modello separato evita che venga sostituita. |
| **Separators of this book** | Come viene diviso in nomi il campo dei personaggi presenti, uno per riga (un a capo è `\n`). Una parola come `and` divide tra gli spazi, quindi *Jack and Jill* resta un solo nome finché non la aggiungi. |
| **My separators (all books)** | Lo stesso per tutti i tuoi libri. I separatori propri del libro hanno la precedenza; se mancano entrambi, si usano quelli integrati. |

**Use these settings for new books** (sotto le impostazioni del modello) salva le impostazioni di questo libro, comprese la lettura con il modello,
il modello e il protocollo, come quelle con cui parte un libro in cui il Knowledge Tracker non è mai stato usato, così un nuovo libro
legge con il tuo modello fin dalla prima esecuzione. I separatori del libro restano con il libro. **Forget the settings for new books** torna
alle impostazioni integrate. I libri che usano già il tracker conservano le proprie impostazioni.

<a id="prompts"></a>

## Prompt

Il messaggio di sistema della lettura (**Knowledge extraction prompt**) e quello del riordino (**Knowledge tidy prompt**) sono
[impostazioni ereditate](../books/prompts.md#inherited-settings): un libro usa il proprio, altrimenti quello della cartella più vicina sopra di esso che ne imposta uno,
altrimenti il tuo, altrimenti il testo integrato che è stato provato con un modello reale.

Impostali nella scheda *Prompts* del libro, sotto *Extension Settings*, nella finestra di dialogo di una cartella, oppure per tutti i tuoi libri in
*Settings → Extension Settings → Knowledge Tracker* (se è vuoto, il testo integrato viene mostrato in grigio). Mantieni il formato di risposta JSON del
testo integrato: il plugin legge la risposta in base a quello. Le istruzioni per `read_part` vengono aggiunte dal plugin quando il modello può leggere
le parti precedenti, quindi nel tuo prompt non servono.
<a id="annotating-with-what-the-characters-know"></a>

## Annotare con ciò che i personaggi sanno

Il blocco qui sopra impedisce al modello di rendere onnisciente un personaggio *mentre scrive*. Gli stessi dati aiutano anche a trovare le sviste che si sono infilate
comunque. Quando un modello [annota una parte](../books/annotations.md#letting-a-model-annotate) (**Annotate with AI**, un intervallo di parti, l'annotazione
automatica, `/generate-annotation`), il tracker gli dice che cosa sapevano i personaggi tracciati di quella parte **quando la parte comincia**,
e l'editor segnala un personaggio che dice, pensa o fa ciò che non può sapere: *Fiora saluta Thomas per nome; secondo i dati non lo ha mai
incontrato.* La nota indica il fatto.

- **I fatti sono quelli della parte, non quelli della fine del libro.** Ciò che un personaggio ha appreso in una parte successiva non è ancora noto; un'informazione che una
  parte successiva ritratta era ancora vera. Ciò che la parte stessa porta (ciò che si apprende, chi si incontra, che cosa smette di essere vero al suo interno) è elencato a parte,
  così la prima metà della parte non viene controllata rispetto alla seconda.
- **Quali personaggi.** Quelli tracciati che compaiono in *Present Characters* della parte, ne sono il punto di vista o sono nominati nel suo testo
  (una parola intera, con qualsiasi uso di maiuscole e minuscole, anche gli alias).
- **Le informazioni che non sono fatti in nessun momento** vengono escluse: quelle che hai ritrattato a mano, quelle che il riordino ha eliminato, quelle che hai rifiutato
  in una revisione.
- **Solo ciò che è registrato.** Al modello viene detto che ciò che i dati non dicono non è un fatto, quindi non segnala un personaggio per una cosa di cui il
  tracker semplicemente non ha mai sentito parlare. *Say that nothing else is known* aggiunge anche "(nobody else)" alle persone che un personaggio ha incontrato.
- Se una parte precedente a quella esaminata non è stata letta dal tracker, i fatti lo dicono: manca ciò che i personaggi vi hanno appreso, e
  con **Process now** eseguito prima si ottiene una revisione migliore.
- I fatti costano token nella richiesta di annotazione, solo per le parti che hanno un personaggio tracciato. Puoi disattivarli con **Give what
  the characters know to the annotation**.

<a id="the-block-as-a-macro"></a>

## Il blocco come macro

Invece dell'inserimento automatico (o in aggiunta) puoi posizionare tu stesso il blocco con la
[macro {%{`{{command::knowledge-tracker-block::<characters>}}`}%}](../templates/macros.md#commands). L'argomento è l'elenco
dei personaggi della scena, così un template può passare il campo della parte:

```
{%{{{command::knowledge-tracker-block::{{presentCharacters}}}}}%}
```

La macro stampa il blocco che **In prompt** sia attivo o no, quindi disattivalo quando usi la macro, altrimenti il modello lo riceve
due volte. La profondità e il ruolo non si applicano alla macro (il blocco fa parte del messaggio che la contiene). Non stampa nulla quando
nessuno dei personaggi elencati è tracciato. La risposta di una macro di comando viene conservata con la parte da cui prosegue quella nuova,
quindi una seconda generazione dalla stessa parte non vede una modifica che hai fatto nel frattempo; una rigenerazione e uno swipe la richiedono di nuovo.

<a id="commands"></a>

## Comandi

Per la [riga di comando](../commands/index.md) e per gli agenti:

| Comando | |
|---|---|
| `knowledge-status` | Le impostazioni e il punto a cui è arrivata l'elaborazione. |
| `list-tracked-characters`, `add-tracked-character`, `update-tracked-character`, `delete-tracked-character` | I personaggi tracciati, indicati per nome, alias o numero. |
| `list-knowledge`, `add-knowledge`, `retract-knowledge`, `restore-knowledge`, `delete-knowledge` | Le informazioni di un personaggio, indicate con il loro numero in `list-knowledge`. |
| `knowledge-process` | Elabora subito (`parts`: al massimo quel numero). Con il modello attivo, `ask true` restituisce ciò che il modello ha trovato come modifiche numerate e le tiene in sospeso: non viene ancora cambiato nulla. La scheda Knowledge aperta mostra un pulsante **changes found by a command** che apre la consueta revisione (Apply / Cancel); un agente le applica con `apply-knowledge-changes`. |
| `apply-knowledge-changes` | Applica le modifiche in sospeso, tutte o quelle con i numeri indicati (come **Apply** nella revisione della scheda). |
| `knowledge-tidy` | Il riordino. Con `ask true` restituisce le modifiche come elenco numerato e le tiene in sospeso (la scheda mostra un pulsante per esaminarle; `apply-knowledge-changes` le applica). |
| `lock-knowledge`, `unlock-knowledge` | Blocca un'informazione (personaggio, numero dell'informazione) in modo che il riordino la lasci stare, oppure la sblocca. |
| `knowledge-reprocess` | Rielabora a partire da una parte (il suo identificativo o la posizione); prima chiede conferma. Con il modello attivo si limita a riportare indietro lo stato, `knowledge-process` legge di nuovo le parti. |
| `knowledge-set-start` | Imposta il punto di partenza; senza una parte, l'inizio del libro. |
| `knowledge-tracker-block` | Il blocco come testo, per la macro. |

La riga di comando divide i suoi argomenti in corrispondenza degli spazi: metti tra virgolette un elenco di personaggi (`/knowledge-tracker-block "Fiora, Mara"`).

<a id="storage"></a>

## Archiviazione

Tutto è salvato con il libro (nei suoi attributi), quindi fa parte dei [backup del libro](../books/backups.md) e delle copie. I
[checkpoint](#returning-to-an-earlier-point) no: sono file tuoi collegati al libro.
