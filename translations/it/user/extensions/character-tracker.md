---
label: Tracker dei personaggi
order: 19
---

# Tracker dei personaggi

Il cast del tuo libro nella barra laterale: un elenco di personaggi con una didascalia, una nota, un'icona e un colore, le relazioni tra di loro e una mappa di quelle relazioni. Un modello può mantenere aggiornate le relazioni a partire dal testo della storia.

<a id="the-characters-tab"></a>

## La scheda Personaggi

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha una scheda **Personaggi** accanto a *Struttura*. Sopra l'elenco c'è una riga di pulsanti: **Aggiungi** (un nuovo personaggio), un menu con l'importazione delle voci del lore, la **Mappa delle relazioni**, un pulsante a forma di fumetto per il prompt e un ingranaggio con le impostazioni del [seguire la storia](#following-the-story) (passa il mouse sopra per vedere i nomi). Sotto di essi, **Relazioni dalla storia** indica fino a che punto la storia è stata letta per ricavare le relazioni; fai clic per aprire il pannello. È presente quando il libro ha due o più personaggi.

Il pulsante a forma di fumetto apre un popover con **Nel prompt**, **Profondità** e un ruolo, come la [Nota dell'autore](authors-note.md); il pulsante è verde finché i personaggi sono nel prompt. Quando *Nel prompt* è selezionato, ogni generazione riceve i personaggi come messaggio: una riga con il nome, la didascalia tra parentesi e la nota di ciascun personaggio, e un elenco delle relazioni (`Mara -> Tomas: employs`, `<->` quando vale in entrambe le direzioni). *Profondità* è il numero di messaggi che seguono (`0` la fine assoluta, dopo le tue istruzioni, `1` subito prima di esse) e il ruolo è *Sistema*, *Assistente* o *Utente*. Il testo sottrae i suoi token allo spazio disponibile per la storia. Non viene inserito nulla finché il libro non ha personaggi. Le impostazioni vengono salvate con il libro.

Il pulsante con la bacchetta magica tra di essi ha le voci di menu **Importa le voci del lore come personaggi** e **Import characters from lore with AI**, vedi [sotto](#importing-characters-from-the-lorebook).

L'elenco è ordinato per nome. Ogni personaggio ha un proprio colore e mostra il suo **nome** con la **didascalia** sotto, in caratteri più piccoli (al massimo due righe). I pulsanti di un personaggio:

| Pulsante | |
|---|---|
| freccia (chevron) | Espande il personaggio per mostrare la sua **icona** e la sua **nota**. |
| penna | Apre il personaggio nella finestra di dialogo. |
| cestino | Elimina il personaggio e tutte le sue relazioni, dopo una conferma. |

I personaggi vengono salvati con il libro non appena li modifichi, quindi sono inclusi nei suoi backup.

![La scheda Personaggi](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Scegliere i personaggi per un turno

Il modulo del [nuovo turno](../books/story-editor.md) ha i campi **Personaggio POV** e **Personaggi presenti**. Restano a testo libero, ma ciascuno ha in fondo un pulsante con l'icona di una persona che elenca i personaggi del libro, ordinati per nome. Un nome scelto dall'elenco del **Personaggio POV** sostituisce ciò che è nel campo; un nome scelto dall'elenco di **Personaggi presenti** viene aggiunto in fondo, dopo una virgola, a meno che non ci sia già. L'elenco viene letto quando lo apri, quindi un personaggio che hai appena aggiunto ne fa parte. Puoi comunque digitare qualsiasi nome, e un nome nel campo non deve per forza essere un personaggio del libro.

<a id="the-character-dialog"></a>

## La finestra di dialogo del personaggio

**Aggiungi** (il pulsante con il segno più; il suggerimento recita *Aggiungi un nuovo personaggio*) e la penna aprono la stessa finestra di dialogo:

| Campo | |
|---|---|
| **Nome** | Obbligatorio. |
| **Didascalia / Slogan** | Poche parole sul personaggio, mostrate nell'elenco e nella mappa. |
| **Nota** | Qualsiasi cosa tu voglia ricordare. |
| **Icona** | Carica un file PNG, JPEG o GIF. Viene ridimensionata a un massimo di 200 x 200 pixel, mantenendo le proporzioni. |
| **Colore** | Sfondo del personaggio nell'elenco e nella mappa. |

I campi vengono applicati con **Salva**.

![Un personaggio con le sue relazioni](../../images/plugin-charactertracker-dialog.png)

Se premi **Annulla** (o Esc) mentre ci sono modifiche non salvate, compresa una relazione che hai compilato ma non ancora aggiunto, ti viene chiesto se scartarle.

![La domanda quando si annulla un personaggio con modifiche non salvate](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relazioni

Quando apri un personaggio esistente, la finestra di dialogo elenca anche le sue relazioni: quelle verso cui il personaggio punta (`→`), quelle che puntano a lui (`←`) e quelle unidirezionali (`↔`), ciascuna con un nome e una didascalia. Una relazione che il modello ha ricavato dalla storia mostra anche la parte da cui proviene.

| Pulsante | |
|---|---|
| lucchetto | Blocca la relazione: il [riordino](#tidying-the-relationships) la lascia stare. |
| penna | Corregge il nome, la didascalia o la direzione. Ciò che correggi è tuo: rileggere la parte non te lo toglie. |
| × | Non è più vera: la relazione va nella cronologia, fuori dalla mappa e dal prompt. |

**Cronologia** elenca le relazioni che sono state sostituite, rimosse o riordinate, con la parte della storia in cui sono terminate. La freccia ne rende di nuovo una attuale, il cestino la elimina definitivamente.

Per aggiungerne una, cerca l'altro personaggio, scegli la **Direzione** (*questo personaggio → altro*, *altro → questo personaggio* oppure *in entrambe le direzioni*), inserisci un **Nome** (ad es. *impiega*, *amici*) e, facoltativamente, una **Didascalia / Slogan**, quindi premi **Add relationship** (il pulsante si trova sopra questi campi). Le relazioni vengono salvate subito. Un nuovo personaggio può ricevere relazioni dopo essere stato salvato.
<a id="following-the-story"></a>

## Seguire la storia

Il pannello **Relazioni dalla storia** permette a un modello di leggere la storia e capire che cosa è cambiato tra i personaggi:
sconosciuti che sono diventati amici, un fidanzamento rotto, un nuovo datore di lavoro, una fiducia trasformata in sospetto. Legge le parti
del ramo attivo in ordine, a partire dal **Start point** (per impostazione predefinita l'inizio del libro; le parti precedenti non vengono mai lette), e
ricorda fin dove è arrivato.

- **Process now** legge le parti non ancora elaborate, **Process next part** solo la successiva. Se la serie è lunga, chiede prima quante
  richieste servirranno. **Aggiorna dalla storia** nella [mappa delle relazioni](#the-relationship-map) fa lo stesso di *Process now*, e
  la mappa mostra le modifiche man mano che vengono applicate.
- Il modello riceve tutti i personaggi del libro con le loro tagline, le relazioni attuali e le parti, e risponde indicando che cosa aggiungere,
  modificare o concludere. Solo i personaggi dell'elenco ricevono relazioni: se la storia ne introduce uno nuovo, aggiungilo prima. Ogni modifica richiede
  una citazione dalla parte. Le modifiche che non sono adatte (un personaggio sconosciuto, una relazione già presente) vengono escluse. Le parti in cui
  non compare nessun personaggio dell'elenco non vengono inviate.
- Cerca ciò che dura (famiglia, amore, amicizia, inimicizia, lavoro, rango, debiti, promesse, fiducia), non una lite o un umore passeggero.
- Un pannello mostra l'avanzamento e ciò che il modello scrive mentre scrive; puoi continuare a leggere e a scrivere. Con **Ask before applying** attivo
  (l'impostazione predefinita) l'esecuzione resta in attesa di te: **Rivedi le modifiche** mostra le modifiche per ogni coppia di personaggi, con la relazione che si conclude barrata
  e il nuovo nome e la nuova tagline, che puoi correggere, insieme alla citazione. Deseleziona ciò che è sbagliato e premi **Applica**; **Annulla** lascia
  tutto com'era, e le stesse parti verranno riproposte la volta successiva.
- Una relazione che cambia non viene sovrascritta: quella vecchia, anche se l'hai scritta tu, finisce nella **Cronologia** nella finestra dei suoi personaggi,
  dove puoi ripristinarla.
- **Processed parts** elenca le parti che sono state lette; **Reprocess from here** annulla tutto ciò che è stato letto a partire da quella parte e dalle successive
  (le relazioni che hai scritto o corretto restano) e le rilegge. Usalo dopo aver riscritto una parte precedente. Una parte rigenerata, uno swipe o
  un altro ramo annullano da soli ciò che derivava dalle parti che non ci sono più, e ripristinano ciò che quelle parti avevano concluso.

<a id="the-log-of-automatic-changes"></a>

### Il registro delle modifiche automatiche

Ciò che viene applicato senza revisione (un'esecuzione con **Ask before applying** disattivato, il riordino automatico, un comando senza `ask`) viene scritto in
**Applied automatically** nel pannello: quali personaggi, da quale parte (o *riordinato*) e che cosa è cambiato (*amici → rivali*). **Revert**
annulla una modifica come se l'avessi deselezionata nella revisione. Una riga viene lasciata stare se nel frattempo hai modificato la relazione a mano.

<a id="returning-to-an-earlier-point"></a>

### Tornare a un punto precedente

Prima di ogni esecuzione che applica modifiche, il plugin crea un **checkpoint** delle relazioni e del punto fino a cui aveva letto.
**Checkpoint** nel pannello elenca quelli del ramo attivo, dal più recente. **Return to this point** annulla quell'esecuzione e tutte le successive,
comprese le modifiche che hai fatto a mano alle relazioni da allora; ciò che avevi viene conservato come checkpoint. I personaggi stessi e le
impostazioni restano come sono adesso. Gli ultimi 20 checkpoint di un libro vengono conservati tra i tuoi file (*Risorse*), non nel libro, quindi i backup e le
copie del libro non li includono.

<a id="tidying-the-relationships"></a>

### Riordinare le relazioni

La mappa viene compilata parte per parte, quindi può dire due volte la stessa cosa o conservare ciò che la storia ha ormai superato. **Riordina le relazioni** interroga il
modello sulle relazioni dei personaggi menzionati nelle ultime parti elaborate. Può **eliminare** una relazione conclusa o che non è mai stata una
relazione, **aggiornare** una che è andata avanti o è formulata male, e **unire** quelle degli stessi due personaggi che dicono la stessa cosa. Ogni
modifica è accompagnata da un motivo e viene rivista come tutte le altre. Le relazioni bloccate restano, così come quelle dei personaggi che non compaiono nelle ultime
parti. Ciò che il riordino conclude finisce nella cronologia come *riordinato*; una relazione che scrive è contrassegnata come *dal riordino*.

<a id="settings"></a>

### Impostazioni

L'ingranaggio contiene le impostazioni del libro:

- **Process new parts automatically** (disattivato per impostazione predefinita): quando una parte è definitiva, il modello la legge (al più tardi prima della generazione successiva), come
  fase di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part). Con **Ask before applying** attivo, la storia viene letta
  solo quando premi **Process now**: una revisione non ti viene mai imposta nel mezzo della scrittura. Quindi disattiva *Ask before applying* per far sì che
  la mappa si aggiorni da sola.
- **Ask before applying**: se disattivato, le modifiche vengono applicate subito e scritte nel registro.
- **Parts per run**: quante parti legge una richiesta.
- **Tidy automatically** e **Tidy after this many parts**: il riordino viene eseguito anche da solo alla fine di un'esecuzione che applica le sue modifiche senza
  chiedere, una volta lette tante parti dall'ultimo riordino. Legge altrettante delle ultime parti.
- **Lorebook for the model**: le voci attivate dalle parti (predefinito), l'intero lorebook, oppure nessuna.
- **Model for the extraction** e **Protocol for the extraction**: se vuoti, si usa il modello del libro.
- **Use these settings for new books** le salva come quelle con cui parte un libro in cui il Character Tracker non è mai stato usato; **Forget the
  settings for new books** torna a quelle predefinite. I libri che hanno personaggi mantengono le proprie impostazioni.

<a id="prompts"></a>

### Prompt

I messaggi di sistema della lettura (**Prompt delle relazioni**) e del riordino (**Prompt del riordino delle relazioni**) sono
[impostazioni ereditate](../books/prompts.md#inherited-settings): un libro usa le proprie, altrimenti quelle della cartella più vicina sopra di esso che ne imposta una, altrimenti le tue,
altrimenti il testo predefinito nella lingua dei tuoi prompt. Impostali nella scheda *Prompt* del libro, sotto *Impostazioni dell'estensione*, nella finestra di una cartella,
oppure per tutti i tuoi libri in *Settings → Extension Settings → Character Tracker*. Mantieni il formato di risposta JSON del testo predefinito: il plugin legge
la risposta in base a quello.
<a id="importing-characters-from-the-lorebook"></a>

## Importare i personaggi dal lorebook

Se i tuoi personaggi sono già nel lorebook, il menu della bacchetta li crea per te. **Import lore entries as
characters** apre una finestra con le voci del lorebook del libro e di tutti i suoi sotto-lorebook, ordinate secondo il loro
*ordine*. Ognuna mostra il nome, una casella di controllo e un'icona **i** che mostra il contenuto della voce in un popover, per dare un'occhiata
veloce prima di decidere; la casella nell'intestazione dell'elenco seleziona o deseleziona tutte le voci. **Importa** crea un personaggio
con il nome di ogni voce selezionata (sottotitolo, nota, icona e colore restano vuoti, da compilare a tuo piacimento), **Chiudi** esce
senza importare.

Le voci non vengono confrontate con i personaggi che hai già: importare due volte la stessa voce crea due personaggi.

![Importare i personaggi dal lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Con un modello

**Importa i personaggi dal lore con l'IA** permette a un modello di leggere il lorebook e di scrivere i personaggi al posto tuo: nome,
sottotitolo, nota e un colore adatto e, se vuoi, anche le relazioni tra loro. Legge ogni voce del
lorebook del libro e dei suoi sotto-lorebook, comprese le voci su luoghi o eventi, dato che un personaggio può essere menzionato solo
nella voce di qualcos'altro.

| Campo | |
|---|---|
| modello | Il modello e il protocollo da usare; all'inizio quello del libro (il tuo modello predefinito se il libro non ne ha). |
| **Importa anche le relazioni tra i personaggi** | Il modello scrive anche le relazioni che trova nel lore (*padre di*, *assume*, *amici*...). La finestra ricorda la tua scelta. |
| **Istruzioni aggiuntive** | Aggiunte al prompt solo per questa importazione, per esempio *solo i personaggi principali* o *scrivi le note in inglese*. |

**Leggi il lore** (oppure <kbd>Ctrl/Cmd+Invio</kbd> in *Istruzioni aggiuntive*) avvia l'operazione. Un lorebook grande viene inviato in più
richieste, ciascuna con tutto ciò che il modello riesce a contenere; ogni richiesta riceve anche l'elenco dei personaggi che hai e di
quelli trovati finora, così il modello usa gli stessi nomi e non elenca due volte lo stesso personaggio. La finestra mostra quale richiesta
è in corso e quanti personaggi ha scritto il modello; il pulsante diventa **Interrompi**, che termina l'importazione e conserva
ciò che è stato trovato fino a quel momento. Una richiesta che fallisce o la cui risposta non può essere letta viene segnalata sotto il pulsante.

Poi la finestra elenca ciò che ha trovato, tutto selezionato:

- **Personaggi**: quelli nuovi (*Nuovo*) e quelli che hai già il cui sottotitolo o la cui nota sono ancora vuoti, o il cui colore
  è quello predefinito (*Completa i campi vuoti*). Un personaggio viene riconosciuto dal nome, senza distinguere maiuscole e spazi. Vengono compilati solo
  i campi vuoti dei tuoi personaggi: un sottotitolo o una nota che hai scritto non vengono mai modificati. I personaggi che sono nel
  tracker e non hanno nulla da aggiungere non sono elencati; la riga sopra l'elenco li conta. Passa il mouse su una nota per leggerla per intero.
- **Relazioni** (se le hai richieste): le relazioni che il libro non ha ancora, ciascuna con i suoi personaggi
  (`→` dall'uno all'altro, `↔` in entrambe le direzioni), il suo nome e il suo sottotitolo.

![L'importazione dal lore: i personaggi trovati dal modello, quelli nuovi e quelli che completa](../../images/plugin-charactertracker-lore-import.png)

Deseleziona ciò che non vuoi e premi **Importa**. Una relazione di un nuovo personaggio che hai deselezionato non viene importata. Eseguendo
di nuovo l'importazione più tardi, viene aggiunto solo ciò che è nuovo.

Il prompt è **Prompt dell'importazione dal lore** in *Settings → Extension Settings → Character Tracker*; lascialo vuoto
per usare quello integrato (mostrato nel campo). Dice al modello cosa cercare; il plugin aggiunge dopo di esso il formato della risposta,
quindi il tuo prompt non deve descrivere il JSON. Il modello risponde in JSON con uno schema; un modello il cui
provider non accetta schemi riceve il formato solo dal prompt.

**Token di lore per richiesta**, accanto, limita quanta parte del lorebook entra in una richiesta. Vuoto, invia tutto ciò che il
contesto del modello può contenere (la sua dimensione e quella della risposta si prendono dalle impostazioni dell'IA; se l'IA non ha una dimensione di contesto, circa 8000
token). Un numero più piccolo genera più richieste con risposte più brevi, il che aiuta un modello che perde il filo con un elenco lungo.

<a id="the-relationship-map"></a>

## La mappa delle relazioni

**Mappa delle relazioni** mostra tutte le relazioni del libro come un grafo. Ogni personaggio che ha una relazione è un
cerchio con la sua icona (o un riquadro se non ne ha una) sul suo colore, con il nome e il sottotitolo; ogni relazione è una freccia
tra due personaggi con il suo nome e il suo sottotitolo. Una freccia punta verso il destinatario; una relazione unidirezionale ha una
freccia a entrambe le estremità. I personaggi senza relazioni non compaiono nella mappa. **Aggiorna dalla storia** legge le parti non ancora elaborate
alla ricerca di cambiamenti, vedi [Seguire la storia](#following-the-story).

![La mappa delle relazioni](../../images/plugin-charactertracker-map.png)

I personaggi sono disposti ad anelli attorno a un personaggio - all'inizio quello con più relazioni: i
personaggi con cui è in relazione stanno sul primo anello, i loro sul secondo e così via. **Fai doppio clic su un personaggio** per
disporre la mappa attorno a lui. Puoi anche trascinare i personaggi, spostare la mappa e fare zoom con la rotellina del mouse.

<a id="commands"></a>

## Comandi

I personaggi sono anche [comandi](../commands/index.md), per la riga di comando e per gli [agenti](../agents.md). Agiscono sul
libro aperto (un agente: sulla sua copia di lavoro), e una scheda Personaggi aperta mostra subito la modifica. Un personaggio è
indicato dal suo **nome** (maiuscole e minuscole non contano), oppure dal suo **numero** in `/list-characters` (l'ordine dei nomi) quando due
personaggi hanno lo stesso nome. Una relazione è indicata dal suo numero in `/list-character-relations`. Un comando che modifica un
personaggio prende solo i campi che gli dai; un testo vuoto cancella un sottotitolo o una nota. L'icona si può impostare solo
nella finestra.

| Comando | Cosa fa |
|---|---|
| `/list-characters` | I personaggi ordinati per nome: sottotitolo, colore, se c'è una nota, numero di relazioni. Solo lettura. |
| `/get-character character` | Un personaggio con la sua nota e le sue relazioni. Solo lettura. |
| `/create-character name [tagline [note [color]]]` | Aggiunge un personaggio. `color` è `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifica un personaggio. |
| `/delete-character character` | Elimina un personaggio con le sue relazioni, dopo una conferma. |
| `/list-character-relations [character]` | Le relazioni, oppure quelle di un personaggio. Solo lettura. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Aggiunge una relazione da `source` a `target` (*assume*), oppure con `bidirectional` `true` una in cui sono alla pari (*amici*). |
| `/update-character-relation relationship [name [tagline]]` | Modifica il nome o il sottotitolo di una relazione. |
| `/delete-character-relation relationship` | Elimina una relazione, dopo una conferma. |
| `/character-relations-status` | Come le relazioni seguono la storia: le impostazioni, fin dove è stata letta. Solo lettura. |
| `/character-relations-process [parts [ask]]` | Legge le parti non ancora elaborate (al massimo `parts`) e applica ciò che è cambiato. Con `ask` `true` restituisce invece le modifiche come elenco numerato. |
| `/apply-character-relation-changes [changes]` | Applica le modifiche in attesa di revisione, tutte o i numeri che indichi (`1,3`). |
| `/character-relations-tidy [ask]` | [Riordina](#tidying-the-relationships) le relazioni. |
| `/character-relations-reprocess part` | Annulla ciò che è stato letto dalla parte indicata e da quelle successive, dopo una conferma. |
| `/character-relations-set-start [part]` | Imposta il punto di partenza; senza una parte, l'inizio del libro. |
| `/character-tracker-map` | I personaggi e le loro relazioni come testo che riceve il prompt. Solo lettura. |

`character-tracker-map` è pensato per la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands): inseriscilo nel
master template, nel prompt dell'utente o in una voce del lorebook per collocare i personaggi dove preferisci nel prompt, al posto dell'inserimento automatico della scheda Personaggi (o in aggiunta a esso). È sempre lo stato attuale dei personaggi, che l'inserimento sia attivo o meno.

Aggiungere e modificare non è distruttivo; lo sono solo i comandi `delete` e la rielaborazione, per i quali si può impostare un agente in modo che ti chieda conferma.

Il [wizard della trama](arc-outline.md) dell'Arc Outline usa gli stessi comandi quando selezioni i suoi strumenti **Personaggi**, così puoi sviluppare il cast mentre parli della trama.

<a id="phone"></a>

## Telefono

La scheda si trova nel cassetto della storia, accanto allo schema, come la [Nota dell'autore](authors-note.md). I pulsanti per il
POV e i personaggi presenti sono anche nel modulo del nuovo turno del telefono.
